package com.employee.manager.User.Api;


import com.employee.manager.User.Domain.CandidateService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping(path="/api/v/candidate")
public class CandidateController {

    private final CandidateService service ;

    public CandidateController(CandidateService service) {
        this.service = service;
    }

    @PostMapping(path="/candidateApply")
    public ResponseEntity<?> candidateApply(
            @RequestPart CandidateRequest request,
            @RequestParam("cv") MultipartFile  cv ,
            @RequestParam("photo") MultipartFile   photo

    ) throws IOException {

        var response = this.service.apply(request , cv , photo);
        return  new ResponseEntity<>(response , HttpStatus.OK);
    }
}
