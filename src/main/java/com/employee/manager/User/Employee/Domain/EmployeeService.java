package com.employee.manager.User.Employee.Domain;


import com.employee.manager.User.Employee.Api.EmployeeRequest;
import com.employee.manager.User.Employee.Api.EmployeeResponse;

import java.util.List;
import java.util.UUID;

public interface EmployeeService {
    EmployeeResponse create(EmployeeRequest request , byte[] file)  ;
    EmployeeResponse update (UUID tracking_id , EmployeeRequest  request) ;
    EmployeeResponse get(UUID tracking_id) ;
    List<EmployeeResponse> all() ;
    void delete(UUID tracking_id , String whoDelete) ;

    EmployeeResponse changePhoto(UUID tracking_id , byte[] file) ;
}
