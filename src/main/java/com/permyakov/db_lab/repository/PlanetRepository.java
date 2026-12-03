package com.permyakov.db_lab.repository;

import com.permyakov.db_lab.entity.Planet;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface PlanetRepository extends JpaRepository<Planet, Long> {

    @EntityGraph(attributePaths = {"atmosphere", "satellites"})
    List<Planet> findAllByOrderByName();

    Optional<Planet> findByNameIgnoreCase(String name);

    @EntityGraph(attributePaths = {"atmosphere", "satellites"})
    @Query("select distinct p from Planet p where p.distanceFromSunMillionKm <= :maxDistance order by p.distanceFromSunMillionKm")
    List<Planet> findWithinDistance(@Param("maxDistance") double maxDistance);
}
