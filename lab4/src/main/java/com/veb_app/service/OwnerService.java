package com.veb_app.service;

import com.veb_app.entity.Owner;
import com.veb_app.repository.OwnerRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class OwnerService {
    private final OwnerRepository repo;
    public OwnerService(OwnerRepository repo) { this.repo = repo; }
    public Owner save(Owner o) { return repo.save(o); }
    public Optional<Owner> findById(Long id) { return repo.findById(id); }
}