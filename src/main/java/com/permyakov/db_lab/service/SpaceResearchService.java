package com.permyakov.db_lab.service;

import com.permyakov.db_lab.entity.Atmosphere;
import com.permyakov.db_lab.entity.Planet;
import com.permyakov.db_lab.entity.Research;
import com.permyakov.db_lab.entity.ResearchStatus;
import com.permyakov.db_lab.entity.Satellite;
import com.permyakov.db_lab.entity.Spacecraft;
import com.permyakov.db_lab.repository.PlanetRepository;
import com.permyakov.db_lab.repository.ResearchRepository;
import com.permyakov.db_lab.repository.SpacecraftRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class SpaceResearchService {

    private final PlanetRepository planetRepository;
    private final SpacecraftRepository spacecraftRepository;
    private final ResearchRepository researchRepository;
    private final EntityManager entityManager;

    public SpaceResearchService(PlanetRepository planetRepository,
                                SpacecraftRepository spacecraftRepository,
                                ResearchRepository researchRepository,
                                EntityManager entityManager) {
        this.planetRepository = planetRepository;
        this.spacecraftRepository = spacecraftRepository;
        this.researchRepository = researchRepository;
        this.entityManager = entityManager;
    }

    @Transactional(readOnly = true)
    public List<Planet> findAllPlanets() {
        return planetRepository.findAllByOrderByName();
    }

    @Transactional(readOnly = true)
    public List<Planet> findPlanetsWithinDistance(double maxDistance) {
        return planetRepository.findWithinDistance(maxDistance);
    }

    @Transactional(readOnly = true)
    public List<Research> findResearchesByStatus(ResearchStatus status) {
        return researchRepository.findByStatus(status);
    }

    @Transactional(readOnly = true)
    public List<Research> findResearchesBySpacecraftNative(String spacecraftName) {
        return researchRepository.findBySpacecraftNameNative(spacecraftName);
    }

    @Transactional(readOnly = true)
    public List<Research> searchResearches(String planetName,
                                           String spacecraftName,
                                           ResearchStatus status,
                                           LocalDate dateFrom,
                                           LocalDate dateTo) {
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<Research> query = criteriaBuilder.createQuery(Research.class);
        Root<Research> research = query.from(Research.class);
        List<Predicate> predicates = new ArrayList<>();

        if (planetName != null && !planetName.isBlank()) {
            Join<Research, Planet> planet = research.join("planet");
            predicates.add(criteriaBuilder.equal(
                    criteriaBuilder.lower(planet.get("name")),
                    planetName.trim().toLowerCase()));
        }
        if (spacecraftName != null && !spacecraftName.isBlank()) {
            Join<Research, Spacecraft> spacecraft = research.join("spacecraft");
            predicates.add(criteriaBuilder.equal(
                    criteriaBuilder.lower(spacecraft.get("name")),
                    spacecraftName.trim().toLowerCase()));
        }
        if (status != null) {
            predicates.add(criteriaBuilder.equal(research.get("status"), status));
        }
        if (dateFrom != null) {
            predicates.add(criteriaBuilder.greaterThanOrEqualTo(research.get("researchDate"), dateFrom));
        }
        if (dateTo != null) {
            predicates.add(criteriaBuilder.lessThanOrEqualTo(research.get("researchDate"), dateTo));
        }

        query.select(research)
                .where(predicates.toArray(Predicate[]::new))
                .orderBy(criteriaBuilder.asc(research.get("researchDate")));
        return entityManager.createQuery(query).getResultList();
    }

    @Transactional
    public void createDemoData() {
        if (planetRepository.count() > 0) {
            return;
        }

        Planet earth = new Planet("Earth", 149.6);
        earth.addSatellite(new Satellite("Moon", 1737.4));
        earth.setAtmosphere(new Atmosphere("Nitrogen", 1.013));

        Planet mars = new Planet("Mars", 227.9);
        mars.addSatellite(new Satellite("Phobos", 11.267));
        mars.addSatellite(new Satellite("Deimos", 6.2));
        mars.setAtmosphere(new Atmosphere("Carbon dioxide", 0.006));

        Planet jupiter = new Planet("Jupiter", 778.5);
        jupiter.addSatellite(new Satellite("Europa", 1560.8));
        jupiter.addSatellite(new Satellite("Ganymede", 2634.1));
        jupiter.setAtmosphere(new Atmosphere("Hydrogen", 1000.0));

        planetRepository.saveAll(List.of(earth, mars, jupiter));

        Spacecraft curiosity = spacecraftRepository.save(new Spacecraft("Curiosity", 2011));
        Spacecraft perseverance = spacecraftRepository.save(new Spacecraft("Perseverance", 2020));
        Spacecraft europaClipper = spacecraftRepository.save(new Spacecraft("Europa Clipper", 2024));

        researchRepository.saveAll(List.of(
                new Research(curiosity, mars, LocalDate.of(2012, 8, 6),
                        ResearchStatus.IN_PROGRESS, "Gale crater exploration"),
                new Research(perseverance, mars, LocalDate.of(2021, 2, 18),
                        ResearchStatus.IN_PROGRESS, "Search for signs of ancient microbial life"),
                new Research(europaClipper, jupiter, LocalDate.of(2030, 4, 11),
                        ResearchStatus.PLANNED, "Study Europa and its subsurface ocean")
        ));
    }
}
