package com.permyakov.db_lab.repository;

import com.permyakov.db_lab.entity.Satellite;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SatelliteRepository extends JpaRepository<Satellite, Long> {

    List<Satellite> findByPlanetNameIgnoreCaseOrderByName(String planetName);
}
