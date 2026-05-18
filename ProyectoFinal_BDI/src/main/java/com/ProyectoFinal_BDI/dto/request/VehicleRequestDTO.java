package com.ProyectoFinal_BDI.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.*;

public class VehicleRequestDTO {

    @NotBlank
    @Size(min = 6, max = 10)
    private String plate;

    @NotBlank
    private String vin;

    @NotNull
    private String chassis;

    @NotNull
    private String series;

    @NotNull
    private String engine;

    @NotNull
    @Min(1)
    private Integer cylinders;

    @NotNull
    private Integer cc;

    @NotNull
    private Double ton;

    @NotNull
    private Integer seats;

    @NotNull
    private Integer axles;

    @NotNull
    @Min(1)
    private Integer model;

    @NotNull
    private Integer ownerId;

    @NotNull
    private Integer lineId;

    @NotNull
    private Integer typeId;

    @NotNull
    private Integer colorId;

    @NotNull
    private Integer useId;

    private String status = "ACTIVO";

    private java.time.LocalDate activationDate;

    // getters
    public String getPlate() { return plate; }
    public String getVin() { return vin; }
    public String getChassis() { return chassis; }
    public String getSeries() { return series; }
    public String getEngine() { return engine; }
    public Integer getCylinders() { return cylinders; }
    public Integer getCc() { return cc; }
    public Double getTon() { return ton; }
    public Integer getSeats() { return seats; }
    public Integer getAxles() { return axles; }
    public Integer getModel() { return model; }
    public Integer getOwnerId() { return ownerId; }
    public Integer getLineId() { return lineId; }
    public Integer getTypeId() { return typeId; }
    public Integer getColorId() { return colorId; }
    public Integer getUseId() { return useId; }
    public String getStatus() { return status; }

    // setters
    public void setPlate(String plate) { this.plate = plate; }
    public void setVin(String vin) { this.vin = vin; }
    public void setChassis(String chassis) { this.chassis = chassis; }
    public void setSeries(String series) { this.series = series; }
    public void setEngine(String engine) { this.engine = engine; }
    public void setCylinders(Integer cylinders) { this.cylinders = cylinders; }
    public void setCc(Integer cc) { this.cc = cc; }
    public void setTon(Double ton) { this.ton = ton; }
    public void setSeats(Integer seats) { this.seats = seats; }
    public void setAxles(Integer axles) { this.axles = axles; }
    public void setModel(Integer model) { this.model = model; }
    public void setOwnerId(Integer ownerId) { this.ownerId = ownerId; }
    public void setLineId(Integer lineId) { this.lineId = lineId; }
    public void setTypeId(Integer typeId) { this.typeId = typeId; }
    public void setColorId(Integer colorId) { this.colorId = colorId; }
    public void setUseId(Integer useId) { this.useId = useId; }
    public void setStatus(String status) { this.status = status; }
    
    public java.time.LocalDate getActivationDate() { return activationDate; }
    public void setActivationDate(java.time.LocalDate activationDate) { this.activationDate = activationDate; }
}