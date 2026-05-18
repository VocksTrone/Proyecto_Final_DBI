package com.ProyectoFinal_BDI.service;

import com.ProyectoFinal_BDI.entity.VehicleType;
import com.ProyectoFinal_BDI.repository.VehicleTypeRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
public class VehicleTypeService {

    private final VehicleTypeRepository repository;

    public VehicleTypeService(VehicleTypeRepository repository) {
        this.repository = repository;
    }

    // GET ALL
    public List<VehicleType> getAll() {
        return repository.findByActiveTrue(Pageable.unpaged()).getContent();
    }

    // GET BY ID
    public VehicleType getById(Integer id) {
        VehicleType t = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tipo no encontrado"));

        if (Boolean.FALSE.equals(t.getActive())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Tipo no disponible");
        }

        return t;
    }

    // CREATE
    public VehicleType save(VehicleType type) {
        type.setActive(true);
        return repository.save(type);
    }

    // UPDATE
    public VehicleType update(Integer id, VehicleType type) {
        VehicleType existing = getById(id);

        existing.setName(type.getName());

        return repository.save(existing);
    }

    // SOFT DELETE
    public void delete(Integer id) {
        VehicleType t = getById(id);
        t.setActive(false);
        repository.save(t);
    }

    // FILTER
    public Page<VehicleType> filter(String name, Pageable pageable) {
        if (name != null) {
            return repository.findByNameContainingIgnoreCaseAndActiveTrue(name, pageable);
        }
        return repository.findByActiveTrue(pageable);
    }
}