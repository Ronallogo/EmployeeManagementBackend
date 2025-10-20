package com.employee.manager.Department.Domain;


import com.employee.manager.Department.Api.DepartmentRequest;
import com.employee.manager.Department.Api.DepartmentResponse;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class DepartmentMapper {

    public DepartmentResponse toResponse(Department entity){
        return new DepartmentResponse(
                entity.getTracking_id() ,
                entity.getTitle(),
                entity.getDescription()
        );
    }


    public Department toEntity(DepartmentRequest request){
            return new Department(
                    request.title() ,
                    request.description()
            );
    }


    public List<DepartmentResponse> toResponses(List<Department> list){
        return list.stream()
                .map(this::toResponse)
                .collect(Collectors.toList()) ;
    }
}
