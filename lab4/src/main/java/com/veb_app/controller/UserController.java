package com.veb_app.controller;

import com.veb_app.dto.*;
import com.veb_app.entity.*;
import com.veb_app.service.OwnerService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final OwnerService ownerService;
    private final PasswordEncoder pwdEnc;

    public UserController(OwnerService os, PasswordEncoder pe) {
        this.ownerService = os;
        this.pwdEnc = pe;
    }

    @PostMapping("/register")
    public OwnerDto register(@RequestBody UserRegistrationDto dto) {
        Owner o = new Owner();
        o.setUsername(dto.getUsername());
        o.setPassword(pwdEnc.encode(dto.getPassword()));
        o.setName(dto.getName());
        o.setBirthDate(dto.getBirthDate());
        o.getRoles().add(Role.USER);
        Owner saved = ownerService.save(o);

        OwnerDto od = new OwnerDto();
        od.setId(saved.getId());
        od.setName(saved.getName());
        od.setBirthDate(saved.getBirthDate());
        od.setCatIds(saved.getCats().stream().map(Cat::getId).toList());
        return od;
    }
}