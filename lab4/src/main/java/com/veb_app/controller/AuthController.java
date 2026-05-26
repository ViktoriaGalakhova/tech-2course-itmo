package com.veb_app.controller;

import org.springframework.http.HttpStatus;
import org.springframework.security.web.authentication.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    // всё обрабатывает Spring Security
    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    public void login() { /* успешный логин возвращает 200 */ }

    @PostMapping("/logout")
    @ResponseStatus(HttpStatus.OK)
    public void logout() { /* успешный логаут — 200 */ }
}