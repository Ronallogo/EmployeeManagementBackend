package com.employee.manager.JobPosition.Domain;


import java.util.UUID;

import com.employee.manager.Shared.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(
        name="job_offer" ,
        indexes = {
                @Index(name="idx_job_offer_tracking" , columnList = "tracking_id") ,
                @Index(name="idx_job_offer_job_id" , columnList = "job_id"),
                @Index(name="idx_job_offer_title" , columnList = "title"),


        }


)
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

    public JobOffer( Long jobId, String description, String title) {
            this.job_id = jobId ;
            this.description = description ;
            this.title = title ;
    }
}
