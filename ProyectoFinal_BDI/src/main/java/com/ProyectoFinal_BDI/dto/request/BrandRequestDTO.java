package com.ProyectoFinal_BDI.dto.request;

import jakarta.validation.constraints.NotBlank;

public class BrandRequestDTO {

    @NotBlank
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}