package com.ProyectoFinal_BDI.dto.response;

public class BrandResponseDTO {

    private Integer id;
    private String name;

    public BrandResponseDTO(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}