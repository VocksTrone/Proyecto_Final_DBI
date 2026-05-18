package com.ProyectoFinal_BDI.dto.response;

public class LineResponseDTO {

    private Integer id;
    private String name;
    private String brandName;

    public LineResponseDTO(Integer id, String name, String brandName) {
        this.id = id;
        this.name = name;
        this.brandName = brandName;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBrandName() {
        return brandName;
    }
}