package com.employee.manager.User.Employee.Api;


import com.employee.manager.User.Employee.Domain.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

@RestController
@RequestMapping(path="/api/v/employee")
public class EmployeeController {
    private final EmployeeService service ;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping(
            path="/create")
    public ResponseEntity<?> create(
            @RequestPart EmployeeRequest request,
            @RequestParam("file") MultipartFile file
    ) throws IOException {

        var response = this.service.create(request ,   file.getBytes());
        return ResponseEntity.ok(response);
    }


    @GetMapping(path="/all")
    public ResponseEntity<?> all(){
        var response = this.service.all() ;
        return new ResponseEntity<>(response , HttpStatus.OK) ;
    }



    @GetMapping(path="/get/{tracking_id}")
    public ResponseEntity<?> get(@PathVariable UUID tracking_id){
        var response = this.service.get(tracking_id) ;
        return new ResponseEntity<>(response  , HttpStatus.OK);
    }


    @PutMapping(path="/update/{tracking_id}")
    public ResponseEntity<?> edit(
            @RequestBody EmployeeRequest  request,
            @PathVariable UUID tracking_id){
            var response = this.service.update(tracking_id , request) ;
            return  new ResponseEntity<>(response , HttpStatus.OK) ;
    }


    @DeleteMapping(path="/delete/{tracking_id}")
    public ResponseEntity<?> delete(
            @PathVariable UUID tracking_id
    ){
        this.service.delete(tracking_id , "sys");
        return new ResponseEntity<>(HttpStatus.OK) ;
    }

    @PatchMapping(path="/changePhoto/{tracking_id}")
    public ResponseEntity<?> changePhoto(
            @PathVariable UUID tracking_id ,
            @RequestParam("file") MultipartFile file

    ) throws IOException {

            var response = this.service.changePhoto(tracking_id , file.getBytes()) ;
            return new ResponseEntity<>(response , HttpStatus.OK)  ;
    }



}
