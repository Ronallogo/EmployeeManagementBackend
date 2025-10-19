package com.employee.manager.JobPosition.Domain;

import com.employee.manager.JobPosition.Api.JobOfferRequest;
import com.employee.manager.JobPosition.Api.JobOfferResponse;
import com.employee.manager.JobPosition.Api.JobPositionRequest;
import com.employee.manager.JobPosition.Api.JobPositionResponse;
import com.employee.manager.JobPosition.Domain.QueryResult.JobOfferData;

import java.util.List;
import java.util.UUID;

public  interface JobPositionService {

    JobPositionResponse create(JobPositionRequest request) ;
    JobPositionResponse update(UUID tracking_id , JobPositionRequest request) ;
    JobPositionResponse get(UUID tracking_id) ;
    void delete(UUID tracking_id) ;
    List<JobPositionResponse> searchByTitle(String title) ;

    List<JobPositionResponse> all();

    JobOfferResponse putAsOffer(JobOfferRequest request);

    List<JobOfferData> getAllJobOffer();
    List<JobOfferResponse> getAllOfferForOneJob(UUID tracking_id);

}
