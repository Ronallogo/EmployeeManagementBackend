package com.employee.manager.Skill.Domain;


import com.employee.manager.Skill.Api.SkillRequiredRequest;
import com.employee.manager.Skill.Api.SkillRequiredResponse;
import com.employee.manager.Skill.SkillEvent.ProvidedJobForSkillRequired;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class SkillRequiredMapper {


    public SkillRequired toEntityOnCreation(
            SkillRequiredRequest  request,
            ProvidedJobForSkillRequired provider ,
            Skill skill){

            return new SkillRequired(
                    new SkillRequiredId(provider.job_id() , skill.getId()) ,
                    skill.getTracking_id() ,
                     provider.job_tracking_id(),
                    request.description()

            ) ;
    }


    public SkillRequiredResponse toResponseOnCreation(SkillRequired entity , String skill_name ,String job_name){
            return new SkillRequiredResponse(
                    entity.getJob_id() ,
                    job_name,
                    entity.getDescription() ,
                    skill_name ,
                    entity.getSkill_id() ,
                    entity.getTracking_id()
            );
    }



}
