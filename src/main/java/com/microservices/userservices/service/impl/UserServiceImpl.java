package com.microservices.userservices.service.impl;

import com.microservices.userservices.entity.Ratings;
import com.microservices.userservices.entity.User;
import com.microservices.userservices.exception.customexceptions.UserAlreadyExistsException;
import com.microservices.userservices.repository.UserRepository;
import com.microservices.userservices.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RestTemplate restTemplate;

    @Override
    public User save(User user) {
        log.info("Saving user with email {}", user.getEmail());
        validateDuplicateUser(user);
        return userRepository.save(user);
    }

    @Override
    public List<User> saveBulk(List<User> users) {
        log.info("UserService :: saveBulk() - size {}", users.size());

        // Extract emails and phone numbers
        List<String> emails = users.stream()
                .map(User::getEmail)
                .toList();

        List<String> phoneNumbers = users.stream()
                .map(User::getPhoneNumber)
                .filter(Objects::nonNull)
                .toList();

        // Fetch all existing users in ONE DB call
        List<User> existingUsers = userRepository
                .findByEmailInOrPhoneNumberIn(emails, phoneNumbers);

        // Convert to lookup sets for fast validation
        Map<String, User> emailMap = existingUsers.stream()
                .collect(Collectors.toMap(User::getEmail, u -> u));

        Map<String, User> phoneMap = existingUsers.stream()
                .filter(u -> u.getPhoneNumber() != null)
                .collect(Collectors.toMap(User::getPhoneNumber, u -> u));

        // Validate duplicates
        for (User user : users) {

            User existingByEmail = emailMap.get(user.getEmail());
            if (existingByEmail != null &&
                    !existingByEmail.getUserId().equals(user.getUserId())) {
                throw new UserAlreadyExistsException(
                        "Duplicate email: " + user.getEmail()
                );
            }

            if (user.getPhoneNumber() != null) {
                User existingByPhone = phoneMap.get(user.getPhoneNumber());
                if (existingByPhone != null &&
                        !existingByPhone.getUserId().equals(user.getUserId())) {
                    throw new UserAlreadyExistsException(
                            "Duplicate phone: " + user.getPhoneNumber()
                    );
                }
            }
        }

        // Save in batch
        return userRepository.saveAll(users);
    }

    @Override
    public User findById(String id) {
        User user =userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        List<Ratings> ratings=restTemplate.getForObject("http://localhost:8081/api/ratings//user/" + user.getUserId(), List.class);
        user.setRatingsList(ratings);
        return user;
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public User update(User user) {

        User existingUser = findById(user.getUserId());

        validateDuplicateUser(user);

        BeanUtils.copyProperties(user, existingUser, "userId");

        return userRepository.save(existingUser);
    }

    @Override
    public void delete(String id) {
        userRepository.delete(findById(id));
        log.info("User deleted with id {}", id);
    }

    private void validateDuplicateUser(User user) {

        userRepository.findByPhoneNumberOrEmail(user.getPhoneNumber(), user.getEmail())
                .ifPresent(existingUser -> {
                    if (!existingUser.getUserId().equals(user.getUserId())) {
                        throw new UserAlreadyExistsException(
                                "User already exists with same phone or email"
                        );
                    }
                });
    }
}