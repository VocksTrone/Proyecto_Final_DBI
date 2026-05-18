package com.ProyectoFinal_BDI.repository;

import com.ProyectoFinal_BDI.entity.Brand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BrandRepository extends JpaRepository<Brand, Integer> {

    Page<Brand> findByActiveTrue(Pageable pageable);

    Page<Brand> findByNameContainingIgnoreCaseAndActiveTrue(String name, Pageable pageable);
}