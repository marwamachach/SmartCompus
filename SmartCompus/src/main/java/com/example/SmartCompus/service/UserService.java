package com.example.SmartCompus.service;


import com.example.SmartCompus.entity.User;


public interface UserService {

    User createUser(User user);
    User getUserById(Integer id);
}
