package com.example.gatewayservice.controller;

import com.example.gatewayservice.config.RabbitMqConfig;
import com.example.gatewayservice.dto.PetRequest;
import com.example.gatewayservice.dto.PetResponse;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cats")
public class CatController {

    private final RabbitTemplate rabbitTemplate;

    public CatController(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @GetMapping("/{id}")
    public PetResponse getCat(@PathVariable Long id) {
        PetRequest request = new PetRequest();
        request.setAction("getById");
        request.setCatId(id);

        PetResponse response = (PetResponse) rabbitTemplate.convertSendAndReceive(
                RabbitMqConfig.PET_EXCHANGE,
                RabbitMqConfig.PET_ROUTING_KEY,
                request);

        if (response == null) {
            throw new RuntimeException("Cat not found");
        }
        return response;
    }
}
