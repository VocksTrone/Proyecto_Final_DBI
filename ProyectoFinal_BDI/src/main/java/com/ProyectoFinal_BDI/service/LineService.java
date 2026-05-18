package com.ProyectoFinal_BDI.service;

import com.ProyectoFinal_BDI.entity.Line;
import com.ProyectoFinal_BDI.entity.Brand;
import com.ProyectoFinal_BDI.repository.LineRepository;
import com.ProyectoFinal_BDI.repository.BrandRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
public class LineService {

    private final LineRepository repository;
    private final BrandRepository brandRepository;

    public LineService(LineRepository repository, BrandRepository brandRepository) {
        this.repository = repository;
        this.brandRepository = brandRepository;
    }

    // GET ALL
    public List<Line> getAll() {
        return repository.findByActiveTrue(Pageable.unpaged()).getContent();
    }

    // GET BY ID
    public Line getById(Integer id) {
        Line l = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Line no encontrada"));

        if (Boolean.FALSE.equals(l.getActive())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Line no disponible");
        }

        return l;
    }

    // CREATE
    public Line save(Line line) {

        Brand brand = brandRepository.findById(line.getBrand().getBrandId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Brand no encontrada"));

        line.setBrand(brand);
        line.setActive(true);

        return repository.save(line);
    }

    // UPDATE
    public Line update(Integer id, Line line) {

        Line existing = getById(id);

        existing.setName(line.getName());

        Brand brand = brandRepository.findById(line.getBrand().getBrandId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Brand no encontrada"));

        existing.setBrand(brand);

        return repository.save(existing);
    }

    // SOFT DELETE
    public void delete(Integer id) {
        Line l = getById(id);
        l.setActive(false);
        repository.save(l);
    }

    // FILTER
    public Page<Line> filter(String name, String brand, Pageable pageable) {

        if (name != null) {
            return repository.findByNameContainingIgnoreCaseAndActiveTrue(name, pageable);
        } else if (brand != null) {
            return repository.findByBrand_NameContainingIgnoreCaseAndActiveTrue(brand, pageable);
        }

        return repository.findByActiveTrue(pageable);
    }
}