package com.employee.manager.JobPosition.Domain;


import com.employee.manager.JobPosition.Api.JobOfferRequest;
import com.employee.manager.JobPosition.Api.JobOfferResponse;
import org.springframework.stereotype.Component;

@Component
public class JobOfferMapper {


    public JobOfferResponse toResponseOnCreation(JobOffer entity , JobPosition job){
        return  new JobOfferResponse(
                entity.getTitle(),
                job.getTitle(),
                entity.getTracking_id() ,
                job.getTracking_id() ,
                entity.getDateCreated() ,
                entity.getDescription()

        );
    }

    public JobOffer toEntityOnCreation(JobOfferRequest request , JobPosition job){
        return new JobOffer(
                 job.getId() ,
                request.description(),
                request.title()
        );
    }


}
