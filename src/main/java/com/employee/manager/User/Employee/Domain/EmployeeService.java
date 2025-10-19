package com.employee.manager.User.Employee.Domain;


import com.employee.manager.User.Employee.Api.EmployeeRequest;
import com.employee.manager.User.Employee.Api.EmployeeResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

public interface EmployeeService {
    EmployeeResponse create(EmployeeRequest request , MultipartFile file) throws IOException;
    EmployeeResponse hired(UUID tracking_id_candidate) ;
    EmployeeResponse update (UUID tracking_id , EmployeeRequest  request) ;
    EmployeeResponse get(UUID tracking_id) ;
    EmployeeResponse getWithPhoto(UUID tracking_id) ;
    List<EmployeeResponse> all() ;

    List<EmployeeResponse> allWithPhoto();

    void delete(UUID tracking_id , String whoDelete) ;

    EmployeeResponse changePhoto(UUID tracking_id , byte[] file) ;
}
