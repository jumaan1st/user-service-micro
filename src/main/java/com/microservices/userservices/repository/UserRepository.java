package com.microservices.userservices.repository;

import com.microservices.userservices.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, String> {

    Optional<User> findByPhoneNumberOrEmail(String phoneNumber, String email);

    List<User> findByEmailInOrPhoneNumberIn(List<String> emails, List<String> phoneNumbers);
}
