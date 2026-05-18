package com.ProyectoFinal_BDI.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "vehicle_use")
@SQLDelete(sql = "UPDATE vehicle_use SET active = false WHERE use_id = ?")
public class VehicleUse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer useId;

    @NotNull
    @Column(nullable = false)
    private String name;

    // Prefijo de placa asociado (P, M, C, TC, R, O, E, CD, CC, MI, A, I, T, D, CA)
    @Column(nullable = true, length = 5)
    private String prefix;

    @Column(nullable = false)
    private Boolean active = true;

    // getters y setters
    public Integer getUseId() {
        return useId;
    }

    public void setUseId(Integer useId) {
        this.useId = useId;
    }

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

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}