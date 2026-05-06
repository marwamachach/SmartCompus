package com.example.SmartCompus.service;

import com.example.SmartCompus.dto.request.CreateUserRequest;
import com.example.SmartCompus.entity.User;

import java.util.List;

public interface UserService {
    List<User> getAllUsers();
    User getUserById(Integer id);
    User createUser(CreateUserRequest request);
}
