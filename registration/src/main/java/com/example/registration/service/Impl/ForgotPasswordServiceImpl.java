package com.example.registration.service.Impl;

import com.example.registration.model.User;
import com.example.registration.repository.UserRepository;
import com.example.registration.service.ForgotPasswordService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ForgotPasswordServiceImpl implements ForgotPasswordService {

    private final UserRepository userRepository;

    public ForgotPasswordServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public String resetPasswordByEmail(String email, String newPassword) {
        if (email == null || email.trim().isEmpty()) {
            return "Email is required";
        }
        if (newPassword == null || newPassword.trim().isEmpty()) {
            return "New password is required";
        }

        Optional<User> optionalUser = userRepository.findByEmailIgnoreCase(email.trim());
        if (optionalUser.isEmpty()) {
            return "No account found with this email";
        }

        User user = optionalUser.get();
        user.setPassword(newPassword.trim());
        userRepository.save(user);

        return "Password has been updated successfully";
    }}
