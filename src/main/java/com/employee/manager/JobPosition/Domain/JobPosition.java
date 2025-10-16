package com.employee.manager.JobPosition.Domain;

import com.employee.manager.Shared.CONTRACT_TYPE;
import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;


@Entity
@Data
@Table(name="job_position")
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

    @Column(name = "contract_type")
    @Enumerated(EnumType.STRING)
    private CONTRACT_TYPE  contract_type ;

}
