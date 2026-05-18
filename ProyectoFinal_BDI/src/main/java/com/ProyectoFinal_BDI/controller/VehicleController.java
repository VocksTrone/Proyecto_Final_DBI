package com.ProyectoFinal_BDI.controller;

import com.ProyectoFinal_BDI.dto.request.VehicleRequestDTO;
import com.ProyectoFinal_BDI.dto.response.VehicleResponseDTO;
import com.ProyectoFinal_BDI.service.VehicleService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

@RestController
@RequestMapping("/vehicles")
@CrossOrigin(origins = "*")
public class VehicleController {

    private final VehicleService service;
    private final com.ProyectoFinal_BDI.service.VehicleSchedulerService schedulerService;

    public VehicleController(VehicleService service, com.ProyectoFinal_BDI.service.VehicleSchedulerService schedulerService) {
        this.service = service;
        this.schedulerService = schedulerService;
    }

    @GetMapping
    public List<VehicleResponseDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{plate}")
    public ResponseEntity<VehicleResponseDTO> getById(@PathVariable String plate) {
        return ResponseEntity.ok(service.getById(plate));
    }

    @PostMapping
    public ResponseEntity<VehicleResponseDTO> create(@Valid @RequestBody VehicleRequestDTO dto) {
        return new ResponseEntity<>(service.save(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{plate}")
    public ResponseEntity<VehicleResponseDTO> update(@PathVariable String plate,
                                                     @Valid @RequestBody VehicleRequestDTO dto) {
        return ResponseEntity.ok(service.update(plate, dto));
    }

    @DeleteMapping("/{plate}")
    public ResponseEntity<Void> delete(@PathVariable String plate) {
        service.delete(plate);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/simulate-expiration")
    public ResponseEntity<Void> simulateExpiration() {
        schedulerService.simulateTimePassageAndExpire();
        return ResponseEntity.ok().build();
    }

    @PostMapping("/reset-demo")
    public ResponseEntity<Void> resetDemo() {
        schedulerService.resetAllDates();
        return ResponseEntity.ok().build();
    }

    @GetMapping("/filter")
    public Page<VehicleResponseDTO> filter(
            @RequestParam(required = false) String plate,
            @RequestParam(required = false) String owner,
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) Integer model,
            @RequestParam(required = false) String status,
            Pageable pageable) {

        return service.filter(plate, owner, brand, model, status, pageable);
    }
}