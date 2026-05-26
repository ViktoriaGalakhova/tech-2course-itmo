package com.example.gatewayservice.dto;

import java.time.LocalDate;

public class UserRegistrationDto {
    private String username;
    private String password;
    private String name;
    private LocalDate birthDate;

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
}
