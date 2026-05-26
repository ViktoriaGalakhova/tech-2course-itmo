package com.example.gatewayservice.service;

import com.example.gatewayservice.dto.CatDto;
import com.example.gatewayservice.dto.OwnerDto;
import org.springframework.stereotype.Service;

@Service
public class GatewayServiceHelper {

    private final OwnerService ownerService;
    private final CatService catService;

    public GatewayServiceHelper(OwnerService ownerService, CatService catService) {
        this.ownerService = ownerService;
        this.catService = catService;
    }

    /**
     * Проверяет, что пользователь с указанным username является владельцем кота с данным catId
     * @param username - имя пользователя (Authentication.getName())
     * @param catId - id кота
     * @return true, если username соответствует ownerId кота, иначе false
     */
    public boolean isOwner(String username, Long catId) {
        OwnerDto ownerDto = ownerService.getOwnerByUsername(username);
        Long ownerId = ownerDto.getId();

        CatDto catDto = catService.getCatById(catId);

        return ownerId.equals(catDto.getOwnerId());
    }
}
