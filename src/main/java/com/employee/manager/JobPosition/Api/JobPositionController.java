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


    @PutMapping(path="/update")
    public ResponseEntity<?> update(
        @RequestParam UUID tracking_id ,
        @RequestBody JobPositionRequest request
    ){
        var response = this.service.update(tracking_id , request) ;
        return  new ResponseEntity<>(response , HttpStatus.OK) ;
    }

    @GetMapping(path="/get")
    public ResponseEntity<?> all(@RequestParam UUID tracking_id){
        var response = this.service.get(tracking_id)  ;
        return  new ResponseEntity<>(response , HttpStatus.OK) ;
    }

    @GetMapping(path="/all")
    public ResponseEntity<?> all(){
        var response = this.service.all() ;
        return new ResponseEntity<>(response , HttpStatus.OK) ;
    }

    @DeleteMapping(path="/delete")
    public ResponseEntity<?> delete(@RequestParam UUID tracking_id){
        this.service.delete(tracking_id);
        return new ResponseEntity<>(HttpStatus.OK) ;
    }


    @GetMapping(path="/searchByTitle")
    public ResponseEntity<?> searchByTitle(@RequestParam String title){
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


    @GetMapping(path = "/allForOneJob")
    public ResponseEntity<?> getAllOfferForOne(
            @RequestParam UUID tracking
    ){
        var response = this.service.getAllOfferForOneJob(tracking);
        return new ResponseEntity<>(response , HttpStatus.OK) ;

    }
}
