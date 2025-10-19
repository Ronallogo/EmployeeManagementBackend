package com.employee.manager.User.Employee.Domain;

import com.employee.manager.User.Employee.Api.CandidateRequest;
import com.employee.manager.User.Employee.Api.CandidateResponse;

import java.util.List;

public interface CandidateService {


    CandidateResponse  apply(CandidateRequest request) ;
    List<CandidateResponse> all() ;

    //CandidateResponse update()

}
