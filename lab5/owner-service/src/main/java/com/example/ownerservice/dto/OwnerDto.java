package com.example.ownerservice.dto;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public class OwnerDto {
    private Long id;
    private String name;
    private LocalDate birthDate;
    private String username;
    private Set<String> roles;
    private List<Long> catIds;

    public OwnerDto() {}

    public OwnerDto(Long id, String name, LocalDate birthDate, String username, Set<String> roles, List<Long> catIds) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
        this.username = username;
        this.roles = roles;
        this.catIds = catIds;
    }

    // Геттеры и сеттеры для всех полей
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public Set<String> getRoles() { return roles; }
    public void setRoles(Set<String> roles) { this.roles = roles; }

    public List<Long> getCatIds() { return catIds; }
    public void setCatIds(List<Long> catIds) { this.catIds = catIds; }
}
