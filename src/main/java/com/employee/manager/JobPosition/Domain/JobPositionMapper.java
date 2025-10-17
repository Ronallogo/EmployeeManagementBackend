package com.employee.manager.JobPosition.Domain;


import com.employee.manager.JobPosition.Api.JobPositionRequest;
import com.employee.manager.JobPosition.Api.JobPositionResponse;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class JobPositionMapper {



    JobPosition toEntity(JobPositionRequest request){
        return  new JobPosition(
                request.title() ,
                request.description() ,
                request.init_salary()
        );
    }

    JobPositionResponse toResponse(JobPosition entity){
        return new JobPositionResponse(
                entity.getTracking_id() ,
                entity.getTitle() ,
                entity.getDescription() ,
                entity.getInit_salary()
        );
    }


    List<JobPositionResponse> toResponses(List<JobPosition> list){
            return  list.stream()
                    .map(this::toResponse)
                    .collect(Collectors.toList());
    }
}
