package com.employee.manager.User.Employee.Domain;

import com.employee.manager.Document.Event.DocumentSaveEvent;
import com.employee.manager.User.Security.Domain.User;
import com.employee.manager.Utils.Utils;
import com.employee.manager.User.Employee.Api.EmployeeRequest;
import com.employee.manager.User.Employee.Api.EmployeeResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;


@Service
public class EmployeeServiceImpl implements  EmployeeService{

    private final EmployeeRepository repo ;

    private final Logger log = LoggerFactory.getLogger("system");

    private final EmployeeMapper mapper ;

    private final ApplicationEventPublisher publisher ;

    private final Utils utils ;



    public EmployeeServiceImpl(EmployeeRepository repo, EmployeeMapper mapper, ApplicationEventPublisher publisher, Utils utils) {
        this.repo = repo;
        this.mapper = mapper;

        this.publisher = publisher;
        this.utils = utils;
    }


    @Override
    public EmployeeResponse create(EmployeeRequest request ,  MultipartFile file) throws IOException {

        log.info("request :  {}  " , request );

        Employee e = this.mapper.toEntity(request) ;
        e.setTracking_id(UUID.randomUUID());



        String pathPhoto =  this.utils.saveFile(file);
        e.setPhoto(pathPhoto);
        e.setHired(true);
        e.setPassword(request.password());
        log.info("{}" , e);
        var result = this.repo.save(e) ;


        this.publisher.publishEvent(new DocumentSaveEvent(
                request.infoFile().title() ,
                pathPhoto ,
                request.infoFile().type().name() ,
                request.infoFile().Description() ,
                e.getTracking_id()
        ));
        return  this.mapper.toResponse(result);
    }

    @Override
    public EmployeeResponse hired(UUID tracking_id_candidate) {
        return null;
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
    public EmployeeResponse getWithPhoto(UUID tracking_id) {
        return null;
    }

    @Override
    public List<EmployeeResponse> all() {
        return this.repo.findAllEmployeeLimit100().stream()
                .map(this.mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<EmployeeResponse> allWithPhoto() {
        return  null ;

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

        result.setPhoto("");
        result = this.repo.save(result) ;
        return this.mapper.toResponse(result) ;
    }
}
