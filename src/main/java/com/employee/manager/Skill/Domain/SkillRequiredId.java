package com.employee.manager.Skill.Domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SkillRequiredId {


    @Column(name="job" , nullable= false , updatable=false)
    private Long job ; 
    @Column(name="skill" , nullable= false , updatable=false)
    private Long skill ; 

}
