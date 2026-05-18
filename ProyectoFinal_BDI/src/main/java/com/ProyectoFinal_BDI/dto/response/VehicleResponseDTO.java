package com.ProyectoFinal_BDI.dto.response;

public class VehicleResponseDTO {

    private String plate;
    private String vin;
    private String model;
    private String chassis;
    private String series;
    private String engine;
    private Integer cylinders;
    private Integer cc;
    private Double ton;
    private Integer seats;
    private Integer axles;
    private String status;
    private java.time.LocalDate activationDate;

    private Integer ownerId;
    private Integer lineId;
    private Integer typeId;
    private Integer colorId;
    private Integer useId;

    private String ownerName;
    private String lineName;
    private String brandName;
    private String typeName;
    private String colorName;
    private String useName;

    public VehicleResponseDTO(String plate, String vin, String model,
                              String chassis, String series, String engine,
                              Integer cylinders, Integer cc, Double ton,
                              Integer seats, Integer axles, String status, java.time.LocalDate activationDate,
                              Integer ownerId, Integer lineId, Integer typeId, Integer colorId, Integer useId,
                              String ownerName, String lineName, String brandName,
                              String typeName, String colorName, String useName) {
        this.plate = plate;
        this.vin = vin;
        this.model = model;
        this.chassis = chassis;
        this.series = series;
        this.engine = engine;
        this.cylinders = cylinders;
        this.cc = cc;
        this.ton = ton;
        this.seats = seats;
        this.axles = axles;
        this.status = status;
        this.activationDate = activationDate;
        this.ownerId = ownerId;
        this.lineId = lineId;
        this.typeId = typeId;
        this.colorId = colorId;
        this.useId = useId;
        this.ownerName = ownerName;
        this.lineName = lineName;
        this.brandName = brandName;
        this.typeName = typeName;
        this.colorName = colorName;
        this.useName = useName;
    }

    // getters
    public String getPlate() { return plate; }
    public String getVin() { return vin; }
    public String getModel() { return model; }
    public String getChassis() { return chassis; }
    public String getSeries() { return series; }
    public String getEngine() { return engine; }
    public Integer getCylinders() { return cylinders; }
    public Integer getCc() { return cc; }
    public Double getTon() { return ton; }
    public Integer getSeats() { return seats; }
    public Integer getAxles() { return axles; }
    public String getStatus() { return status; }
    public java.time.LocalDate getActivationDate() { return activationDate; }
    public Integer getOwnerId() { return ownerId; }
    public Integer getLineId() { return lineId; }
    public Integer getTypeId() { return typeId; }
    public Integer getColorId() { return colorId; }
    public Integer getUseId() { return useId; }
    public String getOwnerName() { return ownerName; }
    public String getLineName() { return lineName; }
    public String getBrandName() { return brandName; }
    public String getTypeName() { return typeName; }
    public String getColorName() { return colorName; }
    public String getUseName() { return useName; }
}