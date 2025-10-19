package com.employee.manager.User.Employee.Api;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record EmployeeResponse(
        UUID tracking_id,
        String name ,
        String surname ,
        String email ,
        LocalDate birthday ,
        String address ,
        String photo ,
        String phone ,
        String job_position  ,
        UUID tracking_id_job_position
) {



}
