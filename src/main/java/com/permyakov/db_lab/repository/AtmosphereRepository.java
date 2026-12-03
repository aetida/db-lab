package com.permyakov.db_lab.repository;

import com.permyakov.db_lab.entity.Atmosphere;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AtmosphereRepository extends JpaRepository<Atmosphere, Long> {

    Optional<Atmosphere> findByPlanetId(Long planetId);
}
