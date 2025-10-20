package com.employee.manager.Skill.Api;


import com.employee.manager.Skill.Domain.SkillRequired;
import com.employee.manager.Skill.Domain.SkillService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping(path="/api/v/skill")
public class SkillController {

    private final SkillService service ;

    public SkillController(SkillService service) {
        this.service = service;
    }

    @PostMapping(path = "/create")
    public ResponseEntity<?> create(SkillRequest request){
        var response = this.service.registerSKill(request) ;
        return  new ResponseEntity<>(response , HttpStatus.OK) ;
    }

    @PostMapping(path = "/putRequired")
    public ResponseEntity<?>  putRequired(SkillRequiredRequest request) throws InterruptedException, ExecutionException {
        var response = this.service.putSkillRequired(request) ;
        return  new ResponseEntity<>(response , HttpStatus.OK) ;
    }


    @PatchMapping(path = "/changeRequirementStatus")
    public ResponseEntity<?> changeStatus(
            @RequestParam UUID tracking_id
    ){

        var response = this.service.changeRequirementStatus(tracking_id);
        return  new ResponseEntity<>(response , HttpStatus.OK) ;
    }


    @PutMapping(path="/update")
    public ResponseEntity<?> update(
            @RequestParam UUID tracking_id ,
            @RequestBody SkillRequest request
    ){
        var response = this.service.updateSkill(tracking_id , request);
        return  new ResponseEntity<>(response , HttpStatus.OK) ;
    }


    @DeleteMapping(path = "/delete")
    public ResponseEntity<?> delete(
            @RequestParam UUID  tracking_id
    ){
        this.service.delete(tracking_id);
        return new ResponseEntity<>(HttpStatus.OK) ;
    }


    @GetMapping(path="/all")
    public ResponseEntity<?> all(){
        var response = this.service.getAll() ;
        return  new ResponseEntity<>(response , HttpStatus.OK) ;
    }

}
