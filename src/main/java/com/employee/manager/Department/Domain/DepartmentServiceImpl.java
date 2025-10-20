package com.employee.manager.Department.Domain;


import com.employee.manager.Department.Api.DepartmentRequest;
import com.employee.manager.Department.Api.DepartmentResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
public class DepartmentServiceImpl  implements  DepartmentService{


    private final DepartmentRepository repo ;
    private final DepartmentMapper mapper ;

    public DepartmentServiceImpl(DepartmentRepository repo, DepartmentMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    @Override
    public DepartmentResponse create(DepartmentRequest request) {

        Department d = this.mapper.toEntity(request) ;
        d.setTracking_id(UUID.randomUUID());

        var result = this.repo.save(d);
        return  this.mapper.toResponse(result);
    }

    @Override
    public List<DepartmentResponse> all() {
        return this.mapper.toResponses(this.repo.findAll());
    }

    @Override
    public DepartmentResponse get(UUID tracking_id) {
        var result = this.repo.findByTrackingId(tracking_id)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND , "department not found")) ;

        return  this.mapper.toResponse(result);
    }

    @Override
    public void delete(UUID tracking_id) {
        var result = this.repo.findByTrackingId(tracking_id)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND , "department not found")) ;
        this.repo.delete(result);
    }

    @Override
    public DepartmentResponse update(UUID tracking_id, DepartmentRequest request) {

        var result = this.repo.findByTrackingId(tracking_id)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND , "department not found")) ;

        result.setDescription(request.description());
        result.setTitle(request.title());

        result = this.repo.save(result);
        return  this.mapper.toResponse(result);
    }
}
