package com.permyakov.db_lab.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "researches")
public class Research {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "spacecraft_id", nullable = false)
    private Spacecraft spacecraft;

    @ManyToOne(optional = false)
    @JoinColumn(name = "planet_id", nullable = false)
    private Planet planet;

    @Column(name = "research_date", nullable = false)
    private LocalDate researchDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ResearchStatus status;

    @Column(length = 1000)
    private String notes;

    protected Research() {
    }

    public Research(Spacecraft spacecraft, Planet planet, LocalDate researchDate,
                    ResearchStatus status, String notes) {
        this.spacecraft = spacecraft;
        this.planet = planet;
        this.researchDate = researchDate;
        this.status = status;
        this.notes = notes;
    }

    public Long getId() {
        return id;
    }

    public Spacecraft getSpacecraft() {
        return spacecraft;
    }

    public Planet getPlanet() {
        return planet;
    }

    public LocalDate getResearchDate() {
        return researchDate;
    }

    public ResearchStatus getStatus() {
        return status;
    }

    public String getNotes() {
        return notes;
    }
}
