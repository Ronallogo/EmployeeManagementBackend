package com.employee.manager.User.Domain;


import com.employee.manager.User.Api.CandidateRequest;
import com.employee.manager.User.Api.CandidateResponse;
import org.springframework.stereotype.Component;

@Component
public class CandidateMapper {

    public CandidateResponse toResponse(Candidate entity){
        return new CandidateResponse(
                entity.getTracking_id() ,
                entity.getName(),
                entity.getSurname(),
                entity.getEmail(),
                entity.getPassword() ,
                entity.getAddress(),
                entity.getPhoto(),
                entity.getPhone(),
                entity.getBirthday() ,
                entity.getDate_apply()

        );
    }


    public Candidate toEntity(CandidateRequest request){
        return new Candidate(
                request.name() ,
                request.surname() ,
                request.email() ,
                request.phone() ,
                request.address() ,
                request.birthday() ,
                request.date_apply()
        );
    }
}
