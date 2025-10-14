package com.EmployeeManagment.Source.Dtos.Responses;

import java.util.UUID;


public  record EmployeeResponse(
        UUID tracking_id,
        String name ,
        String surname ,
        String email ,
        byte[] photo ,
        String job_position  ,
        UUID tracking_id_job_position


) {




}
