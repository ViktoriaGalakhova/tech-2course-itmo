package com.example.gatewayservice.repository;

import com.example.gatewayservice.entity.Cat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.*;

public interface CatRepository extends JpaRepository<Cat, Long> {
    Page<Cat> findByColor(String color, Pageable pageable);
}
