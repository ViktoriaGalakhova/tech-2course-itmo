package com.example.gatewayservice.service;

import com.example.gatewayservice.dto.CatDto;
import com.example.gatewayservice.entity.Cat;
import com.example.gatewayservice.repository.CatRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CatService {

    private final CatRepository repo;

    public CatService(CatRepository repo) {
        this.repo = repo;
    }

    public CatDto getCatById(Long id) {
        Optional<Cat> catOpt = repo.findById(id);
        if (catOpt.isEmpty()) {
            throw new RuntimeException("Cat not found");
        }
        Cat cat = catOpt.get();
        CatDto dto = new CatDto();
        dto.setId(cat.getId());
        dto.setName(cat.getName());
        dto.setBirthDate(cat.getBirthDate());
        dto.setBreed(cat.getBreed());
        dto.setColor(cat.getColor());
        dto.setOwnerId(cat.getOwnerId());
        return dto;
    }

    public Optional<Cat> findById(Long id) {
        return repo.findById(id);
    }

    public Cat save(Cat cat) {
        return repo.save(cat);
    }

    public void deleteById(Long id) {
        repo.deleteById(id);
    }

    public Page<Cat> findAll(Pageable pageable) {
        return repo.findAll(pageable);
    }

    public Page<Cat> findByColor(String color, Pageable pageable) {
        return repo.findByColor(color, pageable);
    }

    public boolean isOwner(String username, Long catId) {
        return false;
    }
}
