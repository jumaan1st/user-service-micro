package com.microservices.userservices.controller;

import com.microservices.userservices.entity.User;
import com.microservices.userservices.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private final UserService userService;

    @PostMapping
    public User createUser(@Valid @RequestBody User user) {
        log.info("UserController :: createUser()");
        return userService.save(user);
    }


    @PostMapping("/bulk")
    public List<User> createUserBulk(@Valid @RequestBody List<User> user) {
        log.info("UserController :: createUser()");
        return userService.saveBulk(user);
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable String id) {
        log.info("UserController :: getUserById() {}", id);
        return userService.findById(id);
    }

    @GetMapping
    public List<User> getAllUsers() {
        log.info("UserController :: getAllUsers()");
        return userService.findAll();
    }

    @PutMapping
    public User updateUser(@Valid @RequestBody User user) {
        log.info("UserController :: updateUser()");
        return userService.update(user);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable String id) {
        log.info("UserController :: deleteUser() {}", id);
        userService.delete(id);
    }
}