package com.employee.manager.Employee.Domain;


import com.employee.manager.Employee.Api.EmployeeRequest;
import com.employee.manager.Employee.Api.EmployeeResponse;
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


    EmployeeResponse toResponse(Employee entity){
        return new EmployeeResponse(
                entity.getTrackingId() ,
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
