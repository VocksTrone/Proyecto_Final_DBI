package com.ProyectoFinal_BDI.service;

import com.ProyectoFinal_BDI.entity.Color;
import com.ProyectoFinal_BDI.repository.ColorRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
public class ColorService {

    private final ColorRepository repository;

    public ColorService(ColorRepository repository) {
        this.repository = repository;
    }

    // GET ALL
    public List<Color> getAll() {
        return repository.findByActiveTrue(Pageable.unpaged()).getContent();
    }

    // GET BY ID
    public Color getById(Integer id) {
        Color c = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Color no encontrado"));

        if (Boolean.FALSE.equals(c.getActive())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Color no disponible");
        }

        return c;
    }

    // CREATE
    public Color save(Color color) {
        color.setActive(true);
        return repository.save(color);
    }

    // UPDATE
    public Color update(Integer id, Color color) {
        Color existing = getById(id);

        existing.setName(color.getName());

        return repository.save(existing);
    }

    // SOFT DELETE
    public void delete(Integer id) {
        Color c = getById(id);
        c.setActive(false);
        repository.save(c);
    }

    // FILTER
    public Page<Color> filter(String name, Pageable pageable) {
        if (name != null) {
            return repository.findByNameContainingIgnoreCaseAndActiveTrue(name, pageable);
        }
        return repository.findByActiveTrue(pageable);
    }
}