package com.employee.manager.Skill.Domain;

import com.employee.manager.Skill.Api.SkillRequest;
import com.employee.manager.Skill.Api.SkillRequiredRequest;
import com.employee.manager.Skill.Api.SkillRequiredResponse;
import com.employee.manager.Skill.Api.SkillResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutionException;

public  interface SkillService {
    
    SkillResponse registerSKill(SkillRequest request) ;
    List<SkillResponse> getAll();
    void delete(UUID tracking_id) ;
    SkillResponse getSkill(UUID tracking_id) ;
    SkillResponse updateSkill(UUID tracking_id , SkillRequest request) ;

    SkillRequiredResponse putSkillRequired(SkillRequiredRequest request) throws InterruptedException, ExecutionException;

    String changeRequirementStatus(UUID tracking) ;



}
