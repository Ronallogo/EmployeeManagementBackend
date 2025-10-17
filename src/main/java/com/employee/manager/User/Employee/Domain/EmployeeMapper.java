package com.employee.manager.User.Employee.Domain;


import com.employee.manager.User.Employee.Api.EmployeeRequest;
import com.employee.manager.User.Employee.Api.EmployeeResponse;
import com.employee.manager.User.Security.Domain.User;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class EmployeeMapper {


    Employee toEntity(EmployeeRequest request){
        return  new Employee(
                request.name() ,
                request.surname() ,
                request.email() ,
                request.phone() ,
                request.address() ,
                request.birthday()

        ) ;
    }


    EmployeeResponse toResponse( User entity){
        return new EmployeeResponse(
                entity.getTracking_id() ,
                entity.getName() ,
                entity.getSurname() ,
                entity.getEmail() ,
                entity.getBirthday() ,
                entity.getAddress()  ,
                entity.getPhoto() ,
                entity.getPhone() ,
                null ,
                null

        ) ;
    }


    List<EmployeeResponse> all(List<Employee> list){
        return list.stream().map(this::toResponse)
                .collect(Collectors.toList()) ;
    }
}
