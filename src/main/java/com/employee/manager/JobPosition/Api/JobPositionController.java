package com.employee.manager.JobPosition.Api;


import com.employee.manager.JobPosition.Domain.JobPosition;
import com.employee.manager.JobPosition.Domain.JobPositionService;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(path="/api/v/job")
public class JobPositionController {


    private final JobPositionService service ;

    public JobPositionController(JobPositionService service) {
        this.service = service;
    }


    @PostMapping(path="/create")
    public ResponseEntity<?> create(@RequestBody JobPositionRequest request){
            var response = this.service.create(request) ;
            return  new ResponseEntity<>(response , HttpStatus.OK) ;
    }


    @PutMapping(path="/update/{tracking_id}")
    public ResponseEntity<?> update(
        @PathVariable UUID tracking_id ,
        @RequestBody JobPositionRequest request
    ){
        var response = this.service.update(tracking_id , request) ;
        return  new ResponseEntity<>(response , HttpStatus.OK) ;
    }

    @GetMapping(path="/get/{tracking_id}")
    public ResponseEntity<?> all(@PathVariable UUID tracking_id){
        var response = this.service.get(tracking_id)  ;
        return  new ResponseEntity<>(response , HttpStatus.OK) ;
    }

    @GetMapping(path="/all")
    public ResponseEntity<?> all(){
        var response = this.service.all() ;
        return new ResponseEntity<>(response , HttpStatus.OK) ;
    }

    @DeleteMapping(path="/delete/{tracking_id}")
    public ResponseEntity<?> delete(@PathVariable UUID tracking_id){
        this.service.delete(tracking_id);
        return new ResponseEntity<>(HttpStatus.OK) ;
    }


    @GetMapping(path="/searchByTitle/{title}")
    public ResponseEntity<?> searchByTitle(@PathVariable String title){
        var response = this.service.searchByTitle(title) ;
        return  new ResponseEntity<>(response, HttpStatus.OK) ;
    }

    @PostMapping(path="/putAsOffer")
    public ResponseEntity<?> putAsOffer(
            @RequestBody JobOfferRequest request
    ){
        var response = this.service.putAsOffer(request);
        return  new ResponseEntity<>(response , HttpStatus.OK) ;
    }

    @GetMapping(path = "/allOffer")
    public ResponseEntity<?> getAllOffer(){
        var response = this.service.getAllJobOffer() ;
        return new ResponseEntity<>(response , HttpStatus.OK) ;
    }
}
