package com.ProyectoFinal_BDI.service;

import com.ProyectoFinal_BDI.dto.request.VehicleUseRequestDTO;
import com.ProyectoFinal_BDI.dto.response.VehicleUseResponseDTO;
import com.ProyectoFinal_BDI.entity.VehicleUse;
import com.ProyectoFinal_BDI.repository.VehicleUseRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VehicleUseService {

    private final VehicleUseRepository repository;

    public VehicleUseService(VehicleUseRepository repository) {
        this.repository = repository;
    }

    // GET ALL
    public List<VehicleUseResponseDTO> getAll() {
        return repository.findByActiveTrue(Pageable.unpaged()).getContent()
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    // GET BY ID
    public VehicleUseResponseDTO getById(Integer id) {
        VehicleUse u = findActive(id);
        return toDTO(u);
    }

    // CREATE
    public VehicleUseResponseDTO save(VehicleUseRequestDTO dto) {
        VehicleUse use = new VehicleUse();
        use.setName(dto.getName());
        use.setPrefix(dto.getPrefix() != null ? dto.getPrefix().toUpperCase() : null);
        use.setActive(true);
        return toDTO(repository.save(use));
    }

    // UPDATE
    public VehicleUseResponseDTO update(Integer id, VehicleUseRequestDTO dto) {
        VehicleUse existing = findActive(id);
        existing.setName(dto.getName());
        existing.setPrefix(dto.getPrefix() != null ? dto.getPrefix().toUpperCase() : existing.getPrefix());
        return toDTO(repository.save(existing));
    }

    // SOFT DELETE
    public void delete(Integer id) {
        VehicleUse u = findActive(id);
        u.setActive(false);
        repository.save(u);
    }

    // FILTER
    public Page<VehicleUseResponseDTO> filter(String name, Pageable pageable) {
        if (name != null) {
            return repository.findByNameContainingIgnoreCaseAndActiveTrue(name, pageable).map(this::toDTO);
        }
        return repository.findByActiveTrue(pageable).map(this::toDTO);
    }

    private VehicleUse findActive(Integer id) {
        VehicleUse u = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Uso no encontrado"));
        if (Boolean.FALSE.equals(u.getActive())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Uso no disponible");
        }
        return u;
    }

    private VehicleUseResponseDTO toDTO(VehicleUse u) {
        return new VehicleUseResponseDTO(u.getUseId(), u.getName(), u.getPrefix());
    }
}