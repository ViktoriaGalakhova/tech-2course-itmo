package com.example.petservice.service;

import com.example.petservice.entity.Cat;
import com.example.petservice.entity.Color;
import com.example.petservice.repository.CatRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CatService {
    private final CatRepository repo;

    public CatService(CatRepository repo) {
        this.repo = repo;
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

    public Page<Cat> findByColor(Color color, Pageable pageable) {
        return repo.findByColor(color, pageable);
    }
}
