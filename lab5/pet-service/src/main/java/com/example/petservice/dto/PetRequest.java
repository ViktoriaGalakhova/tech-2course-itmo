package com.example.petservice.dto;

public class PetRequest {
    private String action;
    private Long catId;

    // геттеры/сеттеры
    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public Long getCatId() { return catId; }
    public void setCatId(Long catId) { this.catId = catId; }
}
