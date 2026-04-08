package com.example.registration.service;

public interface ForgotPasswordService {

    String resetPasswordByEmail(String email, String newPassword);
}
