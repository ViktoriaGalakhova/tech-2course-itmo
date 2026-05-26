package com.example.ownerservice.dto;

import java.time.LocalDate;
import java.util.List;

public class OwnerResponse {
    private Long id;
    private String name;
    private LocalDate birthDate;
    private List<Long> catIds;

    // геттеры/сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    public List<Long> getCatIds() { return catIds; }
    public void setCatIds(List<Long> catIds) { this.catIds = catIds; }
}
