package com.ProyectoFinal_BDI.controller;

import com.ProyectoFinal_BDI.dto.request.OwnerRequestDTO;
import com.ProyectoFinal_BDI.dto.response.OwnerResponseDTO;
import com.ProyectoFinal_BDI.service.OwnerService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/owners")
@CrossOrigin(origins = "*")
public class OwnerController {

    private final OwnerService ownerService;

    public OwnerController(OwnerService ownerService) {
        this.ownerService = ownerService;
    }

    @GetMapping
    public List<OwnerResponseDTO> getAll() {
        return ownerService.getAll();
    }

    @GetMapping("/{id}")
    public OwnerResponseDTO getById(@PathVariable Integer id) {
        return ownerService.getById(id);
    }

    @PostMapping
    public OwnerResponseDTO create(@Valid @RequestBody OwnerRequestDTO owner) {
        return ownerService.save(owner);
    }

    @PutMapping("/{id}")
    public OwnerResponseDTO update(@PathVariable Integer id, @Valid @RequestBody OwnerRequestDTO owner) {
        return ownerService.update(id, owner);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        ownerService.delete(id);
    }
}