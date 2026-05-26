package com.example.ownerservice.service;

import com.example.ownerservice.entity.Owner;
import com.example.ownerservice.repository.OwnerRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class OwnerService {
    private final OwnerRepository repo;

    public OwnerService(OwnerRepository repo) {
        this.repo = repo;
    }

    public Owner save(Owner owner) {
        return repo.save(owner);
    }

    public Optional<Owner> findById(Long id) {
        return repo.findById(id);
    }
}
