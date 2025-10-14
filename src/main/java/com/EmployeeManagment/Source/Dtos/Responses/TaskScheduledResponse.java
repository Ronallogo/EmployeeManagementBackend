package com.EmployeeManagment.Source.Dtos.Responses;


import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Date;
import java.util.UUID;


public  record TaskScheduledResponse(

        UUID tracking_id ,
        String task_name ,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "UTC")
        Date beginning ,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "UTC")
        Date end ,
        boolean status  ,
        String contentTitle ,
        int nbrPerson ,
        String type


) {





}
