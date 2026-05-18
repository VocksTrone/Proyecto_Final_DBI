package com.ProyectoFinal_BDI.dto.request;

import jakarta.validation.constraints.NotBlank;

public class OwnerRequestDTO {

    @NotBlank
    private String name;

    @NotBlank
    private String cui;

    @NotBlank
    private String nit;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCui() {
        return cui;
    }

    public void setCui(String cui) {
        this.cui = cui;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }
}