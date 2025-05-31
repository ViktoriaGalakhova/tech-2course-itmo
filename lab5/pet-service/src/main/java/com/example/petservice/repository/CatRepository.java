package com.example.petservice.repository;

import com.example.petservice.entity.Cat;
import com.example.petservice.entity.Color;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CatRepository extends JpaRepository<Cat, Long> {
    Page<Cat> findByColor(Color color, Pageable pageable);
}
