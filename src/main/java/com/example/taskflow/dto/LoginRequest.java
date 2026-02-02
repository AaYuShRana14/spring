package com.example.taskflow.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;


@Data
public class LoginRequest {

    @NotBlank
    private String email;

    @NotBlank
    private String password;


    @NotBlank
    private  String role;

}
