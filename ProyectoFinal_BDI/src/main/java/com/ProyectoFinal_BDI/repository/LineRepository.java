package com.ProyectoFinal_BDI.repository;

import com.ProyectoFinal_BDI.entity.Line;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface LineRepository extends JpaRepository<Line, Integer> {

    Page<Line> findByActiveTrue(Pageable pageable);

    Page<Line> findByNameContainingIgnoreCaseAndActiveTrue(String name, Pageable pageable);

    Page<Line> findByBrand_NameContainingIgnoreCaseAndActiveTrue(String brand, Pageable pageable);
}