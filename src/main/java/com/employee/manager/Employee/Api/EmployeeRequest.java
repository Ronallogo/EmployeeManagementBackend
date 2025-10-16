package com.employee.manager.Employee.Api;

import com.employee.manager.Employee.Domain.EmployeeRepository;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.NonNull;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record EmployeeRequest(
        String tracking_id ,

        String name ,

        String surname ,

        String address ,

        String phone ,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "UTC")
        LocalDate birthday ,

        String email ,
        String jobPosition

){


}
