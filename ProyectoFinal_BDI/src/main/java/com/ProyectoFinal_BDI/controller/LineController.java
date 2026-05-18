package com.ProyectoFinal_BDI.controller;

import com.ProyectoFinal_BDI.entity.Line;
import com.ProyectoFinal_BDI.service.LineService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@RestController
@RequestMapping("/lines")
@CrossOrigin(origins = "*")
public class LineController {

    private final LineService service;

    public LineController(LineService service) {
        this.service = service;
    }

    @GetMapping
    public List<Line> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Line> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<Line> create(@RequestBody Line line) {
        return new ResponseEntity<>(service.save(line), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Line> update(@PathVariable Integer id, @RequestBody Line line) {
        return ResponseEntity.ok(service.update(id, line));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/filter")
    public Page<Line> filter(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String brand,
            Pageable pageable) {

        return service.filter(name, brand, pageable);
    }
}