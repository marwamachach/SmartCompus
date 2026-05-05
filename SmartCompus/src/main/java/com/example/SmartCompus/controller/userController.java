package com.example.SmartCompus.controller;


import com.example.SmartCompus.entity.User;
import com.example.SmartCompus.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("User")
@RequiredArgsConstructor

public class userController {

    private final UserService userservice;

    @PostMapping
    public User addUser(@RequestBody User user) {
        User usr = userservice.createUser(user);
        return usr;
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable Integer id) {
        return  userservice.getUserById(id);
    }
}
