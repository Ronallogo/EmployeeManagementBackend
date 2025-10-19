package com.employee.manager.Skill.Domain;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface SkillRequiredRepository extends JpaRepository<SkillRequired,  SkillRequiredId> {


}
