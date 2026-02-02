package com.example.taskflow.controller;

import com.example.taskflow.dto.CreateUserRequest;
import com.example.taskflow.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public String createUser(@Valid @RequestBody CreateUserRequest request) {
        return userService.createUser(request);
    }
}
