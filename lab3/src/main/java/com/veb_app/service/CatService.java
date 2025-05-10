package com.veb_app.service;

import com.veb_app.entity.Cat;
import com.veb_app.entity.Color;
import com.veb_app.repository.CatRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CatService {
    private final CatRepository repo;
    public CatService(CatRepository repo) { this.repo = repo; }

    public Optional<Cat> findById(Long id) {
        return repo.findById(id);
    }

    public Cat save(Cat cat) {
        return repo.save(cat);
    }

    public Page<Cat> findAll(Pageable pageable) {
        return repo.findAll(pageable);
    }

    public Page<Cat> findByColor(Color color, Pageable pageable) {
        return repo.findByColor(color, pageable);
    }
}