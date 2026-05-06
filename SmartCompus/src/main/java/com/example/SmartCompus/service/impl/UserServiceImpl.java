package com.example.SmartCompus.service.impl;

import com.example.SmartCompus.dto.request.CreateUserRequest;
import com.example.SmartCompus.entity.User;
import com.example.SmartCompus.exception.CampusException;
import com.example.SmartCompus.repository.UserRepository;
import com.example.SmartCompus.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Integer id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new CampusException("User not found.", HttpStatus.NOT_FOUND));
    }

    @Override
    public User createUser(CreateUserRequest request) {
        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .role(request.getRole())
                .valid(request.getValid())
                .build();
        return userRepository.save(user);
    }
}
