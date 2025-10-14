package com.EmployeeManagment.Source.Dtos.Responses;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Date;
import java.util.UUID;


public  record NotificationResponse(
        UUID tracking_id  ,
        String message  ,
        UUID   employee_id  ,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "UTC")
        Date date  ,
        String type

) {


 ;
}
