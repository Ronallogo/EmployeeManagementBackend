package com.employee.manager.JobPosition.Domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;


@Entity
@Data
@Table(
        name="job_position" ,
        indexes = {
                @Index(name="idx_job_position_tracking_id" , columnList = "tracking_id")
        }

)
@NoArgsConstructor
@AllArgsConstructor
public class JobPosition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id  ;

    @Column(name = "tracking_id" , nullable = false , updatable = false)
    private UUID tracking_id ;

    @Column(name="title" , nullable = false , length = 100)
    private String title ;
    @Column(name="description")
    private String description ;
    @Column(name="init_salary" , nullable = false)
    private Float init_salary ;


    public JobPosition(String title, String description, Float aFloat) {
        this.title = title ;
        this.description = description ;
        this.setInit_salary(aFloat);
    }
}
