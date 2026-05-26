package com.example.ownerservice.controller;

import com.example.ownerservice.dto.OwnerRequest;
import com.example.ownerservice.dto.OwnerResponse;
import com.example.ownerservice.entity.Owner;
import com.example.ownerservice.service.OwnerService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class OwnerMessageListener {
    private final OwnerService ownerService;

    public OwnerMessageListener(OwnerService ownerService) {
        this.ownerService = ownerService;
    }

    @RabbitListener(queues = "owner.queue")
    public OwnerResponse receiveOwnerRequest(OwnerRequest request) {
        if ("getById".equals(request.getAction())) {
            Optional<Owner> owner = ownerService.findById(request.getOwnerId());
            if (owner.isPresent()) {
                Owner o = owner.get();
                OwnerResponse response = new OwnerResponse();
                response.setId(o.getId());
                response.setName(o.getName());
                response.setBirthDate(o.getBirthDate());
                // catIds оставить пустым или получить из другой системы
                return response;
            }
        }
        return null;
    }
}
