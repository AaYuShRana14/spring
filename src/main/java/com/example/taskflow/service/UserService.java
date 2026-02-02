package com.example.taskflow.service;

import com.example.taskflow.dto.CreateUserRequest;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    public String createUser(CreateUserRequest request) {
        return "User created with email: " + request.getEmail();
    }
}
