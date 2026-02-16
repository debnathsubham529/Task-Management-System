package com.example.taskmanagement.service;

import com.example.taskmanagement.entity.Task;
import com.example.taskmanagement.entity.User;

import java.util.List;
import java.util.Optional;

public interface TaskService {
    Task create(Task task);
    List<Task> getByUser(User user);
    List<Task> getAll();
    Optional<Task> getById(Long id);
    Task update(Task task);
    void delete(Long id);
}

