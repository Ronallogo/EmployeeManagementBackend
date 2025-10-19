package com.employee.manager.Skill.Domain;

import org.springframework.stereotype.Component;

import com.employee.manager.Skill.Api.SkillRequest;
import com.employee.manager.Skill.Api.SkillResponse;

import java.util.List;
import java.util.stream.Collectors;


@Component
public class SkillMapper {


    public SkillResponse toResponse(Skill entity){

        return new SkillResponse(
            entity.getTracking_id() , 
            entity.getTitle()
        );

    }

    public Skill toEntity(SkillRequest request){

        return new Skill(
            request.title()
        ) ;
    }

    public List<SkillResponse> toResponses(List<Skill> list){
        return list.stream()
                .map(this::toResponse)
                .collect(Collectors.toList()) ;
    }

}
