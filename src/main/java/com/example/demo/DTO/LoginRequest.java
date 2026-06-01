package com.example.demo.DTO;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public class LoginRequest {
    @Email private String email;
    private String password;
}

