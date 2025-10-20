package com.employee.manager.Department.Domain;

import com.employee.manager.Department.Api.DepartmentRequest;
import com.employee.manager.Department.Api.DepartmentResponse;

import java.util.List;
import java.util.UUID;

public interface DepartmentService {


    DepartmentResponse create(DepartmentRequest request) ;
    List<DepartmentResponse> all() ;
    DepartmentResponse get(UUID tracking_id);

    void delete(UUID tracking_id) ;

    DepartmentResponse update(UUID tracking_id , DepartmentRequest request) ;


}
