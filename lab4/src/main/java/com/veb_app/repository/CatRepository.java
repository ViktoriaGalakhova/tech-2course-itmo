package com.veb_app.repository;

import com.veb_app.entity.Cat;
import com.veb_app.entity.Color;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CatRepository extends JpaRepository<Cat,Long> {
    Page<Cat> findByColor(Color color, Pageable pageable);
}