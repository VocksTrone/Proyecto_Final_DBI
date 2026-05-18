package com.ProyectoFinal_BDI.repository;

import com.ProyectoFinal_BDI.entity.VehicleUse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface VehicleUseRepository extends JpaRepository<VehicleUse, Integer> {

    Page<VehicleUse> findByActiveTrue(Pageable pageable);

    Page<VehicleUse> findByNameContainingIgnoreCaseAndActiveTrue(String name, Pageable pageable);

    java.util.Optional<VehicleUse> findByPrefixIgnoreCaseAndActiveTrue(String prefix);
}