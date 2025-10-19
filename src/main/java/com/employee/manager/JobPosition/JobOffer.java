package com.employee.manager.JobPosition;


import java.util.UUID;

import com.employee.manager.Shared.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="job_offer")
public class JobOffer  extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;

    @Column(name="tracking_id" , nullable = false , updatable = false)
    private UUID tracking_id ;

    @Column(nullable = false)
    private  Long job_id ;

    private String description ;
    @Column(name = "title" , nullable = false)
    private String title ; 
}
