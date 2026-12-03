package com.permyakov.db_lab.repository;

import com.permyakov.db_lab.entity.Spacecraft;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpacecraftRepository extends JpaRepository<Spacecraft, Long> {

    Optional<Spacecraft> findByNameIgnoreCase(String name);
}
