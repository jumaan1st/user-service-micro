package com.microservices.userservices.service;

import com.microservices.userservices.entity.User;

import java.util.List;

public interface UserService {
    User save(User user);

    List<User> saveBulk(List<User> users);

    User findById(String id);

    List<User> findAll();

    User update(User user);

    void delete(String id);

}
