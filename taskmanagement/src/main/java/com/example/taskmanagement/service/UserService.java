package com.example.taskmanagement.service;

import com.example.taskmanagement.entity.User;

import java.util.Optional;

public interface UserService {
    User register(User user);
    Optional<User> findByUsername(String username);
    Optional<User> findById(Long id);
}
