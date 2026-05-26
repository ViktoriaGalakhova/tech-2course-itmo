package com.example.gatewayservice.controller;

import com.example.gatewayservice.config.RabbitMqConfig;
import com.example.gatewayservice.dto.OwnerRequest;
import com.example.gatewayservice.dto.OwnerResponse;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/owners")
public class OwnerController {

    private final RabbitTemplate rabbitTemplate;

    public OwnerController(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @GetMapping("/{id}")
    public OwnerResponse getOwner(@PathVariable Long id) {
        OwnerRequest request = new OwnerRequest();
        request.setAction("getById");
        request.setOwnerId(id);

        OwnerResponse response = (OwnerResponse) rabbitTemplate.convertSendAndReceive(
                RabbitMqConfig.OWNER_EXCHANGE,
                RabbitMqConfig.OWNER_ROUTING_KEY,
                request);

        if (response == null) {
            throw new RuntimeException("Owner not found");
        }
        return response;
    }
}
