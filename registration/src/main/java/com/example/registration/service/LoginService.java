package com.example.registration.service;

import com.example.registration.dto.LoginDTO;
import com.example.registration.model.User;

public interface LoginService {

    String login(LoginDTO loginDTO);
    User getUserByEmail(String email);


}
