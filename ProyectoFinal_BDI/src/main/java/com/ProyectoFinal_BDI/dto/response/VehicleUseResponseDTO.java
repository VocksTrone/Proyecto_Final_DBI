package com.ProyectoFinal_BDI.dto.response;

public class VehicleUseResponseDTO {

    private Integer id;
    private String name;
    private String prefix;

    public VehicleUseResponseDTO(Integer id, String name, String prefix) {
        this.id = id;
        this.name = name;
        this.prefix = prefix;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPrefix() {
        return prefix;
    }
}