package com.ProyectoFinal_BDI.repository;

import com.ProyectoFinal_BDI.entity.Color;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ColorRepository extends JpaRepository<Color, Integer> {

    Page<Color> findByActiveTrue(Pageable pageable);

    Page<Color> findByNameContainingIgnoreCaseAndActiveTrue(String name, Pageable pageable);
}