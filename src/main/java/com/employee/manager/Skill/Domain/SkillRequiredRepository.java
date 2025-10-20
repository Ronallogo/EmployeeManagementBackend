package com.employee.manager.Skill.Domain;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;


@Repository
public interface SkillRequiredRepository extends JpaRepository<SkillRequired,  SkillRequiredId> {



    @Query(value="SELECT * FROM skill_required WHERE tracking_id = :tracking_id" , nativeQuery=true)
    Optional<SkillRequired> findByTrackingId(@Param("tracking_id") UUID tracking_id);

}
