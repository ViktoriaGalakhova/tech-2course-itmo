package com.example.gatewayservice.service;

import com.example.gatewayservice.dto.OwnerDto;
import com.example.gatewayservice.entity.Owner;
import com.example.gatewayservice.repository.OwnerRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class OwnerService {

    private final OwnerRepository repo;

    public OwnerService(OwnerRepository repo) {
        this.repo = repo;
    }

    public OwnerDto getOwnerByUsername(String username) {
        Optional<Owner> ownerOpt = repo.findByUsername(username);
        if (ownerOpt.isEmpty()) {
            throw new RuntimeException("Owner not found");
        }
        Owner owner = ownerOpt.get();
        OwnerDto dto = new OwnerDto();
        dto.setId(owner.getId());
        dto.setName(owner.getName());
        dto.setBirthDate(owner.getBirthDate());
        // Если нужны catIds - добавь их
        return dto;
    }

    public Owner save(Owner owner) {
        return repo.save(owner);
    }

    public Optional<Owner> findById(Long id) {
        return repo.findById(id);
    }

    public Optional<Owner> findByUsername(String username) {
        return repo.findByUsername(username);
    }
}
