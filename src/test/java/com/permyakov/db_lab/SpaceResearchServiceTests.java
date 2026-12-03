package com.permyakov.db_lab;

import com.permyakov.db_lab.entity.ResearchStatus;
import com.permyakov.db_lab.repository.PlanetRepository;
import com.permyakov.db_lab.repository.ResearchRepository;
import com.permyakov.db_lab.service.SpaceResearchService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class SpaceResearchServiceTests {

    @Autowired
    private SpaceResearchService service;

    @Autowired
    private PlanetRepository planetRepository;

    @Autowired
    private ResearchRepository researchRepository;

    @BeforeEach
    void initializeData() {
        service.createDemoData();
    }

    @Test
    void entityRelationshipsAreMapped() {
        var mars = planetRepository.findByNameIgnoreCase("mars").orElseThrow();

        assertThat(mars.getSatellites()).extracting("name")
                .containsExactlyInAnyOrder("Phobos", "Deimos");
        assertThat(mars.getAtmosphere().getPrimaryGas()).isEqualTo("Carbon dioxide");
        assertThat(mars.getResearches()).hasSize(2);
    }

    @Test
    void repositoryQueryTypesWork() {
        assertThat(researchRepository.findByStatus(ResearchStatus.PLANNED)).hasSize(1);
        assertThat(planetRepository.findWithinDistance(300)).extracting("name")
                .containsExactly("Earth", "Mars");
        assertThat(researchRepository.findBySpacecraftNameNative("Curiosity")).hasSize(1);
    }

    @Test
    void criteriaApiAppliesOnlyProvidedFilters() {
        var results = service.searchResearches(
                "Mars", null, ResearchStatus.IN_PROGRESS,
                LocalDate.of(2020, 1, 1), null);

        assertThat(results).hasSize(1);
        assertThat(results.getFirst().getSpacecraft().getName()).isEqualTo("Perseverance");
    }
}
