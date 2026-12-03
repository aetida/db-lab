package com.permyakov.db_lab.web;

import com.permyakov.db_lab.entity.Research;
import com.permyakov.db_lab.entity.ResearchStatus;

import java.time.LocalDate;

public record ResearchResponse(
        Long id,
        String spacecraft,
        String planet,
        LocalDate researchDate,
        ResearchStatus status,
        String notes
) {
    public static ResearchResponse from(Research research) {
        return new ResearchResponse(
                research.getId(),
                research.getSpacecraft().getName(),
                research.getPlanet().getName(),
                research.getResearchDate(),
                research.getStatus(),
                research.getNotes());
    }
}
