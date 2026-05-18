package com.ProyectoFinal_BDI.dto.request;

import jakarta.validation.constraints.NotBlank;

public class VehicleTypeRequestDTO {

    @NotBlank
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}