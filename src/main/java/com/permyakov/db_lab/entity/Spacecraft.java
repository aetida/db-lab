package com.permyakov.db_lab.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "spacecraft")
public class Spacecraft {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(name = "launch_year", nullable = false)
    private int launchYear;

    @OneToMany(mappedBy = "spacecraft", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Research> researches = new ArrayList<>();

    protected Spacecraft() {
    }

    public Spacecraft(String name, int launchYear) {
        this.name = name;
        this.launchYear = launchYear;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getLaunchYear() {
        return launchYear;
    }

    public List<Research> getResearches() {
        return researches;
    }
}
