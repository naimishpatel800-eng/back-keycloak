package com.example.registration.service.Impl;

import com.example.registration.dto.LoginDTO;
import com.example.registration.model.User;
import com.example.registration.repository.UserRepository;
import com.example.registration.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LoginServiceImpl implements LoginService    {

    @Autowired
    private UserRepository userRepository;

    @Override
    public String login(LoginDTO loginDTO) {

        String email = loginDTO.getEmail().trim();
        String password = loginDTO.getPassword().trim();

        Optional<User> optionalUser = userRepository.findByEmailIgnoreCase(email);

        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            if (!user.getPassword().trim().equals(password)) {
                return "Incorrect password";
            }
            return "Login Successful";
        }

        return "Invalid email or password";
    }
    @Override
    public User getUserByEmail(String email) {
        return userRepository.findByEmailIgnoreCase(email.trim()).orElse(null);
    }
}
