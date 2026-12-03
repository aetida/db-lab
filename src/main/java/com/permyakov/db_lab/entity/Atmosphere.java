package com.permyakov.db_lab.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "atmospheres")
public class Atmosphere {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "primary_gas", nullable = false)
    private String primaryGas;

    @Column(name = "surface_pressure_bar", nullable = false)
    private double surfacePressureBar;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "planet_id", nullable = false, unique = true)
    private Planet planet;

    protected Atmosphere() {
    }

    public Atmosphere(String primaryGas, double surfacePressureBar) {
        this.primaryGas = primaryGas;
        this.surfacePressureBar = surfacePressureBar;
    }

    public Long getId() {
        return id;
    }

    public String getPrimaryGas() {
        return primaryGas;
    }

    public double getSurfacePressureBar() {
        return surfacePressureBar;
    }

    public Planet getPlanet() {
        return planet;
    }

    void setPlanet(Planet planet) {
        this.planet = planet;
    }
}
