package com.ProyectoFinal_BDI.service;

import com.ProyectoFinal_BDI.entity.Brand;
import com.ProyectoFinal_BDI.repository.BrandRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
public class BrandService {

    private final BrandRepository repository;

    public BrandService(BrandRepository repository) {
        this.repository = repository;
    }

    // GET ALL
    public List<Brand> getAll() {
        return repository.findByActiveTrue(Pageable.unpaged()).getContent();
    }

    // GET BY ID
    public Brand getById(Integer id) {
        Brand b = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Brand no encontrada"));

        if (Boolean.FALSE.equals(b.getActive())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Brand no disponible");
        }

        return b;
    }

    // CREATE
    public Brand save(Brand brand) {
        brand.setActive(true);
        return repository.save(brand);
    }

    // UPDATE
    public Brand update(Integer id, Brand brand) {
        Brand existing = getById(id);

        existing.setName(brand.getName());

        return repository.save(existing);
    }

    // SOFT DELETE
    public void delete(Integer id) {
        Brand b = getById(id);
        b.setActive(false);
        repository.save(b);
    }

    // FILTER
    public Page<Brand> filter(String name, Pageable pageable) {
        if (name != null) {
            return repository.findByNameContainingIgnoreCaseAndActiveTrue(name, pageable);
        }
        return repository.findByActiveTrue(pageable);
    }
}