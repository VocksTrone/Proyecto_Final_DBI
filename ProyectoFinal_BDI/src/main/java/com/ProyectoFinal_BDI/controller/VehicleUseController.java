package com.ProyectoFinal_BDI.controller;

import com.ProyectoFinal_BDI.dto.request.VehicleUseRequestDTO;
import com.ProyectoFinal_BDI.dto.response.VehicleUseResponseDTO;
import com.ProyectoFinal_BDI.service.VehicleUseService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@RestController
@RequestMapping("/vehicle-uses")
@CrossOrigin(origins = "*")
public class VehicleUseController {

    private final VehicleUseService service;

    public VehicleUseController(VehicleUseService service) {
        this.service = service;
    }

    @GetMapping
    public List<VehicleUseResponseDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<VehicleUseResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<VehicleUseResponseDTO> create(@RequestBody VehicleUseRequestDTO dto) {
        return new ResponseEntity<>(service.save(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<VehicleUseResponseDTO> update(@PathVariable Integer id, @RequestBody VehicleUseRequestDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/filter")
    public Page<VehicleUseResponseDTO> filter(
            @RequestParam(required = false) String name,
            Pageable pageable) {

        return service.filter(name, pageable);
    }
}