package com.example.registration.service.Impl;

import com.example.registration.model.User;
import com.example.registration.repository.UserRepository;
import com.example.registration.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class    UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
        public User registerUser(User user) {

            return  userRepository.save(user);
        }
    }
