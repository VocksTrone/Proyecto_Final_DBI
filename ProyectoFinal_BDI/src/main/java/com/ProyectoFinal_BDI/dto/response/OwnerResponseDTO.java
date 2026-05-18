package com.ProyectoFinal_BDI.dto.response;

public class OwnerResponseDTO {

    private Integer id;
    private String name;
    private String cui;
    private String nit;

    public OwnerResponseDTO(Integer id, String name, String cui, String nit) {
        this.id = id;
        this.name = name;
        this.cui = cui;
        this.nit = nit;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCui() {
        return cui;
    }

    public String getNit() {
        return nit;
    }
}