package com.ProyectoFinal_BDI.repository;

import com.ProyectoFinal_BDI.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, String> {

    Page<Vehicle> findAll(Pageable pageable);

    Page<Vehicle> findByPlateContainingIgnoreCase(String plate, Pageable pageable);

    Page<Vehicle> findByOwner_NameContainingIgnoreCase(String name, Pageable pageable);

    Page<Vehicle> findByLine_Brand_NameContainingIgnoreCase(String brand, Pageable pageable);

    Page<Vehicle> findByModel(Integer model, Pageable pageable);

    Page<Vehicle> findByStatus(String status, Pageable pageable);

    java.util.List<Vehicle> findByStatusAndActivationDateBefore(String status, java.time.LocalDate date);

    java.util.List<Vehicle> findByStatus(String status);
}