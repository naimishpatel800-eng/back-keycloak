package com.example.registration.controller;

import com.example.registration.dto.LoginDTO;
import com.example.registration.model.User;
import com.example.registration.service.LoginService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
       import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;


@Slf4j
@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class LoginController {

    @Autowired
    private LoginService loginService;




    @GetMapping("/hello")
    public String hello() {
        return "Hello from secured API!";
    }

    @GetMapping("/public")
    public String publicApi() {
        return "Public endpoint";
    }
}


//    @PostMapping("/login")
//    public ResponseEntity<?> loginUser(@RequestBody LoginDTO loginDTO) {
//        String result = loginService.login(loginDTO);
//
//
//        if ("Login Successful".equals(result)) {
//            User user = loginService.getUserByEmail(loginDTO.getEmail().trim());
//            if (user == null) {
//                return ResponseEntity.ok("Something went wrong retrieving user");
//            }
//            return ResponseEntity.ok(user);
//        } else {
//            return ResponseEntity.ok(result);
//        }
//
//    }
