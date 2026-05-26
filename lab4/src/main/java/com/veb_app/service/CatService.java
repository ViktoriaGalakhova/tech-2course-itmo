package com.veb_app.service;

import com.veb_app.entity.Cat;
import com.veb_app.entity.Color;
import com.veb_app.repository.CatRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class CatService {
    private final CatRepository repo;
    public CatService(CatRepository repo) { this.repo = repo; }

    public Optional<Cat> findById(Long id) { return repo.findById(id); }
    public Cat save(Cat c) { return repo.save(c); }
    public void deleteById(Long id) { repo.deleteById(id); }
    public Page<Cat> findAll(Pageable p) { return repo.findAll(p); }
    public Page<Cat> findByColor(Color c, Pageable p) { return repo.findByColor(c,p); }

    // проверяет, что текущий User — владелец кота
    public boolean isOwner(String username, Long catId) {
        return repo.findById(catId)
                .map(cat -> cat.getOwner().getUsername().equals(username))
                .orElse(false);
    }
}