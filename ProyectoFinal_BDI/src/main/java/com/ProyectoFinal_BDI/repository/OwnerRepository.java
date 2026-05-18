package com.ProyectoFinal_BDI.repository;

import com.ProyectoFinal_BDI.entity.Owner;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OwnerRepository extends JpaRepository<Owner, Integer> {
}