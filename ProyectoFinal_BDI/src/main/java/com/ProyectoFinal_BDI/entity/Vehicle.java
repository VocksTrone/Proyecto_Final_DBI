package com.ProyectoFinal_BDI.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "vehicle")
public class Vehicle {

    @Id
    @NotNull
    @Size(min = 6, max = 10)
    @Column(name = "plate", nullable = false)
    private String plate;

    @NotNull
    @Size(min = 17, max = 17)
    @Column(name = "vin", nullable = false, unique = true)
    private String vin;

    @Column(name = "chassis", nullable = false, unique = true)
    private String chassis;

    @Column(name = "series", nullable = false, unique = true)
    private String series;

    @Column(name = "engine", nullable = false)
    private String engine;

    @NotNull
    @Column(name = "cylinders", nullable = false)
    private Integer cylinders;

    @Column(name = "cc", nullable = false)
    private Integer cc;

    @Column(name = "ton", nullable = false)
    private Double ton;

    @Column(name = "seats", nullable = false)
    private Integer seats;

    @Column(name = "axles", nullable = false)
    private Integer axles;

    @NotNull
    @Column(name = "model", nullable = false)
    private Integer model;

    @ManyToOne
    @JoinColumn(name = "owner_id", nullable = false)
    private Owner owner;

    @ManyToOne
    @JoinColumn(name = "line_id", nullable = false)
    private Line line;

    @ManyToOne
    @JoinColumn(name = "type_id", nullable = false)
    private VehicleType type;

    @ManyToOne
    @JoinColumn(name = "color_id", nullable = false)
    private Color color;

    @ManyToOne
    @JoinColumn(name = "use_id", nullable = false)
    private VehicleUse use;

    @Column(name = "active", nullable = false)
    private Boolean active = true;

    @Column(name = "status", nullable = false, columnDefinition = "varchar(255) default 'ACTIVO'")
    private String status = "ACTIVO";

    @Column(name = "activation_date", nullable = false, columnDefinition = "date default CURRENT_DATE")
    private java.time.LocalDate activationDate = java.time.LocalDate.now();

    public Vehicle() {
    }

    public String getPlate() {
        return plate;
    }

    public void setPlate(String plate) {
        this.plate = plate;
    }

    public String getVin() {
        return vin;
    }

    public void setVin(String vin) {
        this.vin = vin;
    }

    public String getChassis() {
        return chassis;
    }

    public void setChassis(String chassis) {
        this.chassis = chassis;
    }

    public String getSeries() {
        return series;
    }

    public void setSeries(String series) {
        this.series = series;
    }

    public String getEngine() {
        return engine;
    }

    public void setEngine(String engine) {
        this.engine = engine;
    }

    public Integer getCylinders() {
        return cylinders;
    }

    public void setCylinders(Integer cylinders) {
        this.cylinders = cylinders;
    }

    public Integer getCc() {
        return cc;
    }

    public void setCc(Integer cc) {
        this.cc = cc;
    }

    public Double getTon() {
        return ton;
    }

    public void setTon(Double ton) {
        this.ton = ton;
    }

    public Integer getSeats() {
        return seats;
    }

    public void setSeats(Integer seats) {
        this.seats = seats;
    }

    public Integer getAxles() {
        return axles;
    }

    public void setAxles(Integer axles) {
        this.axles = axles;
    }

    public Integer getModel() {
        return model;
    }

    public void setModel(Integer model) {
        this.model = model;
    }

    public Owner getOwner() {
        return owner;
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
    }

    public Line getLine() {
        return line;
    }

    public void setLine(Line line) {
        this.line = line;
    }

    public VehicleType getType() {
        return type;
    }

    public void setType(VehicleType type) {
        this.type = type;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public VehicleUse getUse() {
        return use;
    }

    public void setUse(VehicleUse use) {
        this.use = use;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public java.time.LocalDate getActivationDate() {
        return activationDate;
    }

    public void setActivationDate(java.time.LocalDate activationDate) {
        this.activationDate = activationDate;
    }
}