package com.ProyectoFinal_BDI.dto.request;

import jakarta.validation.constraints.NotBlank;

public class VehicleUseRequestDTO {

    @NotBlank
    private String name;

    // Prefijo de placa que corresponde a este uso (P, M, C, TC, etc.)
    private String prefix;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }
}