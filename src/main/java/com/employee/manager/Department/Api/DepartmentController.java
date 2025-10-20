package com.employee.manager.Department.Api;


import com.employee.manager.Department.Domain.DepartmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(path="/api/v/department")
public class DepartmentController {

    private final DepartmentService service ;

    public DepartmentController(DepartmentService service) {
        this.service = service;
    }


    @PostMapping(path="/create")
    public ResponseEntity<?> create(
            @RequestBody DepartmentRequest request
    ){
        var response = this.service.create(request) ;
        return  new ResponseEntity<>(response , HttpStatus.CREATED);
    }

    @GetMapping(path ="/get")
    public  ResponseEntity<?> get(@RequestParam UUID tracking_id){
        var response = this.service.get(tracking_id) ;
        return  new ResponseEntity<>(response , HttpStatus.FOUND) ;
    }

    @GetMapping(path ="/all")
    public ResponseEntity<?> all(){
        var response = this.service.all() ;
        return  new ResponseEntity<>(response , HttpStatus.OK) ;

    }


    @PutMapping(path = "/update")
    public ResponseEntity<?> update(
            @RequestParam UUID tracking_id ,
            @RequestBody DepartmentRequest request

    ){
        var response = this.service.update(tracking_id , request);
        return  new ResponseEntity<>(response , HttpStatus.OK);
    }


    @DeleteMapping(path = "/delete")
    public ResponseEntity<?> delete(
            @RequestParam UUID tracking_id
    ){
        this.service.delete(tracking_id);
        return  new ResponseEntity<>(HttpStatus.OK);
    }
}
