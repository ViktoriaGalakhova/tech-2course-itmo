package com.example.ownerservice.dto;

public class OwnerRequest {
    private String action;
    private Long ownerId;

    // геттеры/сеттеры
    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public Long getOwnerId() { return ownerId; }
    public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }
}
