package com.EmployeeManagment.Source.Dtos.Requests;


import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Date;
import java.util.UUID;


public record AbsenceRequest(
       UUID tracking_id ,
       @JsonFormat(shape = JsonFormat.Shape.STRING ,pattern = "",  timezone = "utc")
       Date absence_day ,
       String reason ,
       String email

) {





}
