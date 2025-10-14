package com.EmployeeManagment.Source.Dtos.Requests;


import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Date;
import java.util.UUID;


public record RepartitionRequest(

        UUID employee_id ,
        UUID taskScheduled  ,
        String function  ,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "UTC")
        Date date


) {








}
