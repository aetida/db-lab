package com.permyakov.db_lab.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "planets")
public class Planet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(name = "distance_from_sun_million_km", nullable = false)
    private double distanceFromSunMillionKm;

    @OneToMany(mappedBy = "planet", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Satellite> satellites = new ArrayList<>();

    @OneToOne(mappedBy = "planet", cascade = CascadeType.ALL, orphanRemoval = true)
    private Atmosphere atmosphere;

    @OneToMany(mappedBy = "planet", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Research> researches = new ArrayList<>();

    protected Planet() {
    }

    public Planet(String name, double distanceFromSunMillionKm) {
        this.name = name;
        this.distanceFromSunMillionKm = distanceFromSunMillionKm;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getDistanceFromSunMillionKm() {
        return distanceFromSunMillionKm;
    }

    public List<Satellite> getSatellites() {
        return satellites;
    }

    public Atmosphere getAtmosphere() {
        return atmosphere;
    }

    public List<Research> getResearches() {
        return researches;
    }

    public void addSatellite(Satellite satellite) {
        satellites.add(satellite);
        satellite.setPlanet(this);
    }

    public void setAtmosphere(Atmosphere atmosphere) {
        this.atmosphere = atmosphere;
        if (atmosphere != null) {
            atmosphere.setPlanet(this);
        }
    }
}
