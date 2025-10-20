package com.employee.manager.Contract.Api;

import lombok.Builder;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Builder
public  record ContractResponse(

        UUID tracking_id  ,
        UUID tracking_id_employee  ,
        String name ,
        String surname ,
        LocalDate birthday ,
        String phone ,
        String address ,
        String email ,
        UUID tracking_id_job ,
        String job_name  ,
        LocalDateTime date_created

) {
}
