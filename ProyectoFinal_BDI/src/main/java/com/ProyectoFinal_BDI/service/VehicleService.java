package com.ProyectoFinal_BDI.service;

import com.ProyectoFinal_BDI.dto.request.VehicleRequestDTO;
import com.ProyectoFinal_BDI.dto.response.VehicleResponseDTO;
import com.ProyectoFinal_BDI.entity.*;
import com.ProyectoFinal_BDI.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.stream.Collectors;

import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;
    private final OwnerRepository ownerRepository;
    private final LineRepository lineRepository;
    private final VehicleTypeRepository typeRepository;
    private final ColorRepository colorRepository;
    private final VehicleUseRepository useRepository;

    public VehicleService(VehicleRepository vehicleRepository,
                          OwnerRepository ownerRepository,
                          LineRepository lineRepository,
                          VehicleTypeRepository typeRepository,
                          ColorRepository colorRepository,
                          VehicleUseRepository useRepository) {
        this.vehicleRepository = vehicleRepository;
        this.ownerRepository = ownerRepository;
        this.lineRepository = lineRepository;
        this.typeRepository = typeRepository;
        this.colorRepository = colorRepository;
        this.useRepository = useRepository;
    }

    // GET ALL (todos los registros para permitir administración de inactivos)
    public List<VehicleResponseDTO> getAll() {
        return vehicleRepository.findAll(Pageable.unpaged())
                .getContent()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // GET BY ID
    public VehicleResponseDTO getById(String plate) {
        Vehicle v = vehicleRepository.findById(plate)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vehículo no encontrado"));

        return mapToDTO(v);
    }

    // CREATE
    public VehicleResponseDTO save(VehicleRequestDTO dto) {

        Vehicle v = mapToEntity(dto);
        
        String plate = v.getPlate().toUpperCase().replaceAll("\\s+", "");
        v.setPlate(plate);

        if (vehicleRepository.existsById(v.getPlate())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La placa " + v.getPlate() + " ya existe");
        }

        // Extraer el prefijo de la placa (letras al inicio) y asignar el uso automáticamente
        String platePrefix = plate.replaceAll("[^A-Z].*", ""); // ej: "P123ABC" -> "P", "TC456" -> "TC"
        if (!platePrefix.isEmpty()) {
            useRepository.findByPrefixIgnoreCaseAndActiveTrue(platePrefix)
                .ifPresent(v::setUse);
        }

        v.setStatus("ACTIVO");
        v.setActive(true);
        v.setActivationDate(java.time.LocalDate.now());

        return mapToDTO(vehicleRepository.save(v));
    }

    // UPDATE - permitir cambios de dueño, motor, color, uso y datos técnicos editables
    public VehicleResponseDTO update(String plate, VehicleRequestDTO dto) {

        Vehicle v = vehicleRepository.findById(plate)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vehículo no encontrado"));

        // Permitir cambios de datos editables: engine (motor), dueño, color, uso, cilindros, cc, ton, asientos, ejes, modelo
        v.setEngine(dto.getEngine());
        v.setCylinders(dto.getCylinders());
        v.setCc(dto.getCc());
        v.setTon(dto.getTon());
        v.setSeats(dto.getSeats());
        v.setAxles(dto.getAxles());
        v.setModel(dto.getModel());
        
        String newStatus = dto.getStatus() == null ? "ACTIVO" : dto.getStatus();
        
        // Si estaba inactivo y pasa a activo, es una renovación
        if (!"ACTIVO".equals(v.getStatus()) && "ACTIVO".equals(newStatus)) {
            v.setActivationDate(java.time.LocalDate.now());
        }
        
        v.setStatus(newStatus);
        v.setActive("ACTIVO".equals(v.getStatus()));

        // Cambio de dueño
        v.setOwner(ownerRepository.findById(dto.getOwnerId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Owner no encontrado")));

        // Cambio de color
        v.setColor(colorRepository.findById(dto.getColorId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Color no encontrado")));

        // Cambio de uso
        v.setUse(useRepository.findById(dto.getUseId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Use no encontrado")));

        // NO se permiten cambios en: placa, VIN, chasis, serie (datos técnicos inmutables)

        return mapToDTO(vehicleRepository.save(v));
    }

    // SOFT DELETE
    public void delete(String plate) {
        Vehicle v = vehicleRepository.findById(plate)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vehículo no encontrado"));

        v.setActive(false);
        v.setStatus("INACTIVO_IMPAGO");
        vehicleRepository.save(v);
    }

    // FILTER + PAGINACIÓN
    public Page<VehicleResponseDTO> filter(
            String plate,
            String owner,
            String brand,
            Integer model,
            String status,
            Pageable pageable) {

        Page<Vehicle> page;

        if (plate != null && !plate.isEmpty()) {
            page = vehicleRepository.findByPlateContainingIgnoreCase(plate, pageable);
        } else if (owner != null && !owner.isEmpty()) {
            page = vehicleRepository.findByOwner_NameContainingIgnoreCase(owner, pageable);
        } else if (brand != null && !brand.isEmpty()) {
            page = vehicleRepository.findByLine_Brand_NameContainingIgnoreCase(brand, pageable);
        } else if (model != null) {
            page = vehicleRepository.findByModel(model, pageable);
        } else if (status != null && !status.isEmpty()) {
            page = vehicleRepository.findByStatus(status, pageable);
        } else {
            page = vehicleRepository.findAll(pageable);
        }

        return page.map(this::mapToDTO);
    }

    // DTO → ENTITY
    private Vehicle mapToEntity(VehicleRequestDTO dto) {
        Vehicle v = new Vehicle();

        v.setPlate(dto.getPlate());
        v.setVin(dto.getVin());
        v.setChassis(dto.getChassis());
        v.setSeries(dto.getSeries());
        v.setEngine(dto.getEngine());
        v.setCylinders(dto.getCylinders());
        v.setCc(dto.getCc());
        v.setTon(dto.getTon());
        v.setSeats(dto.getSeats());
        v.setAxles(dto.getAxles());
        v.setModel(dto.getModel());

        v.setOwner(ownerRepository.findById(dto.getOwnerId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Owner no encontrado")));

        v.setLine(lineRepository.findById(dto.getLineId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Line no encontrado")));

        v.setType(typeRepository.findById(dto.getTypeId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Type no encontrado")));

        v.setColor(colorRepository.findById(dto.getColorId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Color no encontrado")));

        v.setUse(useRepository.findById(dto.getUseId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Use no encontrado")));

        return v;
    }

    // ENTITY → DTO
    private VehicleResponseDTO mapToDTO(Vehicle v) {
        return new VehicleResponseDTO(
                v.getPlate(),
                v.getVin(),
                String.valueOf(v.getModel()),
                v.getChassis(),
                v.getSeries(),
                v.getEngine(),
                v.getCylinders(),
                v.getCc(),
                v.getTon(),
                v.getSeats(),
                v.getAxles(),
                v.getStatus(),
                v.getActivationDate(),
                v.getOwner().getOwnerId(),
                v.getLine().getLineId(),
                v.getType().getTypeId(),
                v.getColor().getColorId(),
                v.getUse().getUseId(),
                v.getOwner().getName(),
                v.getLine().getName(),
                v.getLine().getBrand().getName(),
                v.getType().getName(),
                v.getColor().getName(),
                v.getUse().getName()
        );
    }
}