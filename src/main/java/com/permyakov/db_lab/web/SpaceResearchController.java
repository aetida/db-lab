package com.permyakov.db_lab.web;

import com.permyakov.db_lab.entity.ResearchStatus;
import com.permyakov.db_lab.service.SpaceResearchService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api")
public class SpaceResearchController {

    private final SpaceResearchService service;

    public SpaceResearchController(SpaceResearchService service) {
        this.service = service;
    }

    @PostMapping("/demo-data")
    public void createDemoData() {
        service.createDemoData();
    }

    @GetMapping("/planets")
    public List<PlanetResponse> findPlanets(
            @RequestParam(required = false) Double maxDistance) {
        var planets = maxDistance == null
                ? service.findAllPlanets()
                : service.findPlanetsWithinDistance(maxDistance);
        return planets.stream().map(PlanetResponse::from).toList();
    }

    @GetMapping("/researches/by-status")
    public List<ResearchResponse> findByStatus(@RequestParam ResearchStatus status) {
        return service.findResearchesByStatus(status).stream()
                .map(ResearchResponse::from)
                .toList();
    }

    @GetMapping("/researches/by-spacecraft")
    public List<ResearchResponse> findBySpacecraft(@RequestParam String name) {
        return service.findResearchesBySpacecraftNative(name).stream()
                .map(ResearchResponse::from)
                .toList();
    }

    @GetMapping("/researches/search")
    public List<ResearchResponse> search(
            @RequestParam(required = false) String planet,
            @RequestParam(required = false) String spacecraft,
            @RequestParam(required = false) ResearchStatus status,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateTo) {
        return service.searchResearches(planet, spacecraft, status, dateFrom, dateTo).stream()
                .map(ResearchResponse::from)
                .toList();
    }
}
