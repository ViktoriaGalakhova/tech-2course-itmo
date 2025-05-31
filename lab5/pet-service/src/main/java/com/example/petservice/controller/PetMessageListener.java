package com.example.petservice.controller;

import com.example.petservice.dto.PetRequest;
import com.example.petservice.dto.PetResponse;
import com.example.petservice.entity.Cat;
import com.example.petservice.service.CatService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class PetMessageListener {
    private final CatService catService;

    public PetMessageListener(CatService catService) {
        this.catService = catService;
    }

    @RabbitListener(queues = "pet.queue")
    public PetResponse receivePetRequest(PetRequest request) {
        if ("getById".equals(request.getAction())) {
            Optional<Cat> cat = catService.findById(request.getCatId());
            if (cat.isPresent()) {
                Cat c = cat.get();
                PetResponse response = new PetResponse();
                response.setId(c.getId());
                response.setName(c.getName());
                response.setBirthDate(c.getBirthDate());
                response.setBreed(c.getBreed());
                response.setColor(c.getColor().name());
                response.setOwnerId(c.getOwnerId());
                return response;
            }
        }
        return null;
    }
}
