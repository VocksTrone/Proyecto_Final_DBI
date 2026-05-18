package com.ProyectoFinal_BDI.repository;

import com.ProyectoFinal_BDI.entity.VehicleType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface VehicleTypeRepository extends JpaRepository<VehicleType, Integer> {

    Page<VehicleType> findByActiveTrue(Pageable pageable);

    Page<VehicleType> findByNameContainingIgnoreCaseAndActiveTrue(String name, Pageable pageable);
}