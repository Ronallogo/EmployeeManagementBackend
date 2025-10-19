package com.employee.manager.User.Employee.Api;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;
import java.util.UUID;

public record EmployeeRequest(
        String tracking_id ,
        String name ,
        String surname ,
        String address ,
        String phone ,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "UTC")
        LocalDate birthday ,
        String password ,
        String email ,
        UUID jobPosition  ,
        InfoFile infoFile




){


}
