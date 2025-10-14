package com.EmployeeManagment.Source.Dtos.Requests;


import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Date;
import java.util.UUID;


public  record TimeOffApplyRequest(


        UUID employee_id,
        String apply  ,
        boolean validate  ,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "UTC")
        Date beginning ,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "UTC")
        Date end ,
        String type
) {









}
