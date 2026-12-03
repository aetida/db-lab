package com.permyakov.db_lab.web;

import com.permyakov.db_lab.entity.Planet;

import java.util.List;

public record PlanetResponse(
        Long id,
        String name,
        double distanceFromSunMillionKm,
        AtmosphereResponse atmosphere,
        List<SatelliteResponse> satellites
) {
    public static PlanetResponse from(Planet planet) {
        AtmosphereResponse atmosphere = planet.getAtmosphere() == null
                ? null
                : new AtmosphereResponse(
                        planet.getAtmosphere().getId(),
                        planet.getAtmosphere().getPrimaryGas(),
                        planet.getAtmosphere().getSurfacePressureBar());

        List<SatelliteResponse> satellites = planet.getSatellites().stream()
                .map(satellite -> new SatelliteResponse(
                        satellite.getId(), satellite.getName(), satellite.getRadiusKm()))
                .toList();

        return new PlanetResponse(
                planet.getId(), planet.getName(), planet.getDistanceFromSunMillionKm(),
                atmosphere, satellites);
    }

    public record AtmosphereResponse(Long id, String primaryGas, double surfacePressureBar) {
    }

    public record SatelliteResponse(Long id, String name, double radiusKm) {
    }
}
