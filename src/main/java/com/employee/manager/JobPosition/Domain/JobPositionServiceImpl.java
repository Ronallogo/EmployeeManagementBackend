package com.employee.manager.JobPosition.Domain;


import com.employee.manager.JobPosition.Api.JobOfferRequest;
import com.employee.manager.JobPosition.Api.JobOfferResponse;
import com.employee.manager.JobPosition.Api.JobPositionRequest;
import com.employee.manager.JobPosition.Api.JobPositionResponse;
import com.employee.manager.JobPosition.Domain.QueryResult.JobOfferData;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;



@Service
public class JobPositionServiceImpl  implements  JobPositionService{

    private final JobPositionRepository repo ;
    private final JobPositionMapper mapper ;
    private final JobOfferMapper offerMapper ;

    private final JobOfferRepository offerRepository ;

    public JobPositionServiceImpl(JobPositionRepository repo, JobPositionMapper mapper, JobOfferMapper offerMapper, JobOfferRepository offerRepository) {
        this.repo = repo;
        this.mapper = mapper;
        this.offerMapper = offerMapper;
        this.offerRepository = offerRepository;
    }


    @Override
    public JobPositionResponse create(JobPositionRequest request) {

        JobPosition job = this.mapper.toEntity(request) ;
        job.setTracking_id(UUID.randomUUID());

        var result = this.repo.save(job) ;
        return  this.mapper.toResponse(result);
    }

    @Override
    public JobPositionResponse update(UUID tracking_id, JobPositionRequest request) {

        var result = this.repo.findByTrackingId(tracking_id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND , "job_position not found")) ;

        result.setDescription(request.description());
        result.setTitle(request.title());
        result.setInit_salary(request.init_salary());

        result = this.repo.save(result) ;
        return this.mapper.toResponse(result);
    }

    @Override
    public JobPositionResponse get(UUID tracking_id) {

        var result = this.repo.findByTrackingId(tracking_id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND , "job_position not found")) ;

        return  this.mapper.toResponse(result);
    }

    @Override
    public void delete(UUID tracking_id) {
        var result = this.repo.findByTrackingId(tracking_id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND , "job_position not found")) ;

        this.repo.delete(result);
    }

    @Override
    public List<JobPositionResponse> searchByTitle(String title) {

        List<JobPosition> result = this.repo.searchByTitle(title) ;
        return this.mapper.toResponses(result);
    }

    @Override
    public List<JobPositionResponse> all() {
        List<JobPosition> result = this.repo.findAll() ;
        return this.mapper.toResponses(result);
    }

    @Override
    public JobOfferResponse putAsOffer(JobOfferRequest request) {

        var  job = this.repo.findByTrackingId(request.job_tracking_id())
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND , "job_position not found")) ;

        JobOffer offer = this.offerMapper.toEntityOnCreation(request , job);

        offer.setTracking_id(UUID.randomUUID());

        var result = this.offerRepository.save(offer);

        return  this.offerMapper.toResponseOnCreation(result , job);
    }

    @Override
    public List<JobOfferData> getAllJobOffer() {
        return this.offerRepository.findAllWithJobInfo();
    }

    @Override
    public List<JobOfferData> getAllOfferForOneJob(UUID tracking_id) {
        return this.offerRepository.findAllWithJobInfoForOne(tracking_id);
    }


}
