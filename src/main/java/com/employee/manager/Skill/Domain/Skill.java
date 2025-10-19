package com.employee.manager.Skill.Domain;

import com.employee.manager.Shared.BaseEntity;
import com.fasterxml.jackson.databind.annotation.EnumNaming;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(
        name="skill" ,
        indexes = {
                @Index(name = "idx_skill_tracking_id" , columnList = "tracking_id")
        }

)
public class Skill extends BaseEntity {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long Id ;

    @Column(name = "tracking_id"  , nullable = false)
    private UUID tracking_id ;

    @Column(name = "title" , nullable = false , length = 50)
    private String title ;



    public Skill(String title2) {

        this.title = title2 ; 
         
    }

     






}
