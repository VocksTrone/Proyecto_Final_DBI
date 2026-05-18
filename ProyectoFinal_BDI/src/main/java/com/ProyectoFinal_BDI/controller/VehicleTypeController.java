package com.ProyectoFinal_BDI.controller;

import com.ProyectoFinal_BDI.entity.VehicleType;
import com.ProyectoFinal_BDI.service.VehicleTypeService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@RestController
@RequestMapping("/vehicle-types")
@CrossOrigin(origins = "*")
public class VehicleTypeController {

    private final VehicleTypeService service;

    public VehicleTypeController(VehicleTypeService service) {
        this.service = service;
    }

    @GetMapping
    public List<VehicleType> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<VehicleType> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<VehicleType> create(@RequestBody VehicleType type) {
        return new ResponseEntity<>(service.save(type), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<VehicleType> update(@PathVariable Integer id, @RequestBody VehicleType type) {
        return ResponseEntity.ok(service.update(id, type));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/filter")
    public Page<VehicleType> filter(
            @RequestParam(required = false) String name,
            Pageable pageable) {

        return service.filter(name, pageable);
    }
}