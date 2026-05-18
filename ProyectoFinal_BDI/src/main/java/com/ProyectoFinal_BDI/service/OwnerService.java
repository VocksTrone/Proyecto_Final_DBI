package com.ProyectoFinal_BDI.service;

import com.ProyectoFinal_BDI.dto.request.OwnerRequestDTO;
import com.ProyectoFinal_BDI.dto.response.OwnerResponseDTO;
import com.ProyectoFinal_BDI.entity.Owner;
import com.ProyectoFinal_BDI.repository.OwnerRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.stream.Collectors;

import java.util.List;

@Service
public class OwnerService {

    private final OwnerRepository ownerRepository;

    public OwnerService(OwnerRepository ownerRepository) {
        this.ownerRepository = ownerRepository;
    }

    // GET ALL
    public List<OwnerResponseDTO> getAll() {
        return ownerRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // GET BY ID
    public OwnerResponseDTO getById(Integer id) {
        Owner owner = ownerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Owner no encontrado"));
        return mapToDTO(owner);
    }

    // CREATE
    public OwnerResponseDTO save(OwnerRequestDTO dto) {
        Owner owner = mapToEntity(dto);
        return mapToDTO(ownerRepository.save(owner));
    }

    // UPDATE
    public OwnerResponseDTO update(Integer id, OwnerRequestDTO dto) {

        Owner existing = ownerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Owner no encontrado"));

        Owner owner = mapToEntity(dto);
        owner.setOwnerId(id);

        return mapToDTO(ownerRepository.save(owner));
    }

    // DELETE
    public void delete(Integer id) {
        if (!ownerRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Owner no encontrado");
        }
        ownerRepository.deleteById(id);
    }

    // MAPPERS
    private OwnerResponseDTO mapToDTO(Owner owner) {
        return new OwnerResponseDTO(
                owner.getOwnerId(),
                owner.getName(),
                owner.getCui(),
                owner.getNit()
        );
    }

    private Owner mapToEntity(OwnerRequestDTO dto) {
        Owner owner = new Owner();
        owner.setName(dto.getName());
        owner.setCui(dto.getCui());
        owner.setNit(dto.getNit());
        return owner;
    }
}