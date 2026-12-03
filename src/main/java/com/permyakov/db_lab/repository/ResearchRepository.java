package com.permyakov.db_lab.repository;

import com.permyakov.db_lab.entity.Research;
import com.permyakov.db_lab.entity.ResearchStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ResearchRepository extends JpaRepository<Research, Long> {

    List<Research> findByStatus(ResearchStatus status);

    @Query(value = """
            select r.*
            from researches r
            join spacecraft s on s.id = r.spacecraft_id
            where lower(s.name) = lower(:spacecraftName)
            order by r.research_date
            """, nativeQuery = true)
    List<Research> findBySpacecraftNameNative(@Param("spacecraftName") String spacecraftName);
}
