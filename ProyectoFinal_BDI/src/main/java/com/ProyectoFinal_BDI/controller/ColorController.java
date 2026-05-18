package com.ProyectoFinal_BDI.controller;

import com.ProyectoFinal_BDI.entity.Color;
import com.ProyectoFinal_BDI.service.ColorService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@RestController
@RequestMapping("/colors")
@CrossOrigin(origins = "*")
public class ColorController {

    private final ColorService service;

    public ColorController(ColorService service) {
        this.service = service;
    }

    @GetMapping
    public List<Color> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Color> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<Color> create(@RequestBody Color color) {
        return new ResponseEntity<>(service.save(color), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Color> update(@PathVariable Integer id, @RequestBody Color color) {
        return ResponseEntity.ok(service.update(id, color));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/filter")
    public Page<Color> filter(
            @RequestParam(required = false) String name,
            Pageable pageable) {

        return service.filter(name, pageable);
    }
}