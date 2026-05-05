package com.example.SmartCompus.service.impl;

import com.example.SmartCompus.entity.User;
import com.example.SmartCompus.repository.UserRepository;
import com.example.SmartCompus.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl  implements UserService {
    private final UserRepository userRepository;

    @Override
    public User createUser(User user) {
      User usr = userRepository.save(user);
        return usr;
    }

    @Override
    public User getUserById(Integer id) {
        return userRepository.getReferenceById(id);
    }
}
