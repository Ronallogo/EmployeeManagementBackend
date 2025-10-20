package com.employee.manager.Skill.Domain;

import java.util.UUID;

import com.employee.manager.Shared.BaseEntity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;



@EqualsAndHashCode(callSuper = true)
@Data

@NoArgsConstructor
@Entity
@Table(name = "skill_required" ,
        indexes = {

            @Index(name="idx_skill_required_job_tracking_id" , columnList = "job_id") ,
            @Index(name="idx_skill_required_skill_tracking_id" , columnList = "skill_id") ,
            @Index(name="idx_skill_required_job_skill_tracking_id" , columnList = "job_id,skill_id") ,
            @Index(name="idx_skill_required_required" , columnList = "required") ,
        }

)
public class SkillRequired  extends  BaseEntity{

    @EmbeddedId
    private SkillRequiredId id ; 
    @Column(name="skill_id" , nullable=false , updatable=false)
    private UUID skill_id ;
    @Column(name="job_id" , nullable= false , updatable= false)
    private UUID job_id ;
    @Column(name="description")
    private String description ;

    @Column(name="tracking_id" , nullable = false)
    private UUID tracking_id ;
    @Column
    private boolean required  = true ;


    public SkillRequired(SkillRequiredId Id, UUID skillTrackingId, UUID jobTrackingId,  String description) {

        this.setId(Id);
        this.setSkill_id(skillTrackingId);
        this.setJob_id(jobTrackingId);
        this.setDescription(description);
    }
}
