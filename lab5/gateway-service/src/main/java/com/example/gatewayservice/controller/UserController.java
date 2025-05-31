package com.example.gatewayservice.controller;

import com.example.gatewayservice.dto.UserRegistrationDto;
import com.example.gatewayservice.entity.Owner;
import com.example.gatewayservice.entity.Role;
import com.example.gatewayservice.service.OwnerService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final OwnerService ownerService;
    private final PasswordEncoder passwordEncoder;

    public UserController(OwnerService ownerService, PasswordEncoder passwordEncoder) {
        this.ownerService = ownerService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public Owner register(@RequestBody UserRegistrationDto dto) {
        Owner owner = new Owner();
        owner.setUsername(dto.getUsername());
        owner.setPassword(passwordEncoder.encode(dto.getPassword()));
        owner.setName(dto.getName());
        owner.setBirthDate(dto.getBirthDate());
        owner.getRoles().add(Role.USER);
        return ownerService.save(owner);
    }
}
