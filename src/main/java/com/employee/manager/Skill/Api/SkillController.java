package com.employee.manager.Skill.Api;


import com.employee.manager.Skill.Domain.SkillRequired;
import com.employee.manager.Skill.Domain.SkillService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
