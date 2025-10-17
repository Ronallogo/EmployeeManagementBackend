package com.employee.manager.JobPosition.Domain;

import com.employee.manager.JobPosition.Api.JobPositionRequest;
import com.employee.manager.JobPosition.Api.JobPositionResponse;

import java.util.List;
import java.util.UUID;

public  interface JobPositionService {

    JobPositionResponse create(JobPositionRequest request) ;
    JobPositionResponse update(UUID tracking_id , JobPositionRequest request) ;
    JobPositionResponse get(UUID tracking_id) ;
    void delete(UUID tracking_id) ;
    List<JobPositionResponse> searchByTitle(String title) ;

    List<JobPositionResponse> all();
}
