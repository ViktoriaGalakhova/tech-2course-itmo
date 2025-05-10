package com.veb_app.repository;

import com.veb_app.entity.Cat;
import com.veb_app.entity.Color;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CatRepository extends JpaRepository<Cat, Long> {
    Page<Cat> findByColor(Color color, Pageable pageable);
}