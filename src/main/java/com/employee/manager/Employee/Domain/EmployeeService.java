package com.employee.manager.Employee.Domain;


import com.employee.manager.Employee.Api.EmployeeRequest;
import com.employee.manager.Employee.Api.EmployeeResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

public interface EmployeeService {
    EmployeeResponse create(EmployeeRequest request , byte[] file)  ;
    EmployeeResponse update (UUID tracking_id , EmployeeRequest  request) ;
    EmployeeResponse get(UUID tracking_id) ;
    List<EmployeeResponse> all() ;
    void delete(UUID tracking_id , String whoDelete) ;
}
