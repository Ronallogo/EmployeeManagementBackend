package com.employee.manager.User.Employee.Domain;

import com.employee.manager.User.Employee.Api.EmployeeRequest;
import com.employee.manager.User.Employee.Api.EmployeeResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;


@Service
public class EmployeeServiceImpl implements  EmployeeService{

    private final EmployeeRepository repo ;

    private final Logger log = LoggerFactory.getLogger("system");

    private final EmployeeMapper mapper ;

    public EmployeeServiceImpl(EmployeeRepository repo, EmployeeMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }


    @Override
    public EmployeeResponse create(EmployeeRequest request , byte[] file) {

        log.info("request :  {}  " , request );

        Employee e = this.mapper.toEntity(request) ;
        e.setTracking_id(UUID.randomUUID());
        log.info("{}" , e);
        e.setPhoto(file);
        e.setHired(true);
        var result = this.repo.save(e) ;
        return  this.mapper.toResponse(result);
    }

    @Override
    public EmployeeResponse update(UUID tracking_id, EmployeeRequest request) {


        var result = this.repo.findByTrackingId(tracking_id)
            .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND)) ;

        Employee e = this.mapper.toEntity(request) ;

        e.setId(result.getId());
        e.setTracking_id(tracking_id);
        e.setPhoto(result.getPhoto());

        result = this.repo.save(e) ;

        return this.mapper.toResponse(result) ;

    }

    @Override
    public EmployeeResponse get(UUID tracking_id) {
        var result = this.repo.findByTrackingId(tracking_id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND)) ;

        return this.mapper.toResponse(result) ;
    }

    @Override
    public List<EmployeeResponse> all() {
        return this.repo.findAll().stream()
                .map(this.mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(UUID tracking_id, String whoDelete) {
        var result = this.repo.findByTrackingId(tracking_id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND)) ;

        this.repo.deleteById(result.getId());

    }

    @Override
    public EmployeeResponse changePhoto(UUID tracking_id, byte[] file) {

        var result = this.repo.findByTrackingId(tracking_id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND  , "Employee not found")) ;

        result.setPhoto(file);
        result = this.repo.save(result) ;
        return this.mapper.toResponse(result) ;
    }
}
