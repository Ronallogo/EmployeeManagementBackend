package com.employee.manager.Skill.Domain;

import java.util.UUID;

import com.employee.manager.Shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;



@EqualsAndHashCode(callSuper = true)
@Data

@NoArgsConstructor
@Entity
@Table
public class SkillRequired  extends  BaseEntity{

    @EmbeddedId
    private SkillRequiredId id ; 
    @Column(name="skill_id" , nullable=false , updatable=false)
    private UUID skill_id ; 
    @Column(name="job_id" , nullable= false , updatable= false)
    private UUID job_id ;
    @Column(name="description")
    private String description ;


    public SkillRequired(SkillRequiredId Id, UUID skillTrackingId, UUID jobTrackingId,  String description) {

        this.setId(Id);
        this.setSkill_id(skillTrackingId);
        this.setJob_id(jobTrackingId);
        this.setDescription(description);
    }
}
