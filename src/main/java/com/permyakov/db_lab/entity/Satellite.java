package com.permyakov.db_lab.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "satellites")
public class Satellite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "radius_km", nullable = false)
    private double radiusKm;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "planet_id", nullable = false)
    private Planet planet;

    protected Satellite() {
    }

    public Satellite(String name, double radiusKm) {
        this.name = name;
        this.radiusKm = radiusKm;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getRadiusKm() {
        return radiusKm;
    }

    public Planet getPlanet() {
        return planet;
    }

    void setPlanet(Planet planet) {
        this.planet = planet;
    }
}
