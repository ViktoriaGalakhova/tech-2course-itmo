package com.example.gatewayservice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    public void login() { }

    @PostMapping("/logout")
    @ResponseStatus(HttpStatus.OK)
    public void logout() { }
}
