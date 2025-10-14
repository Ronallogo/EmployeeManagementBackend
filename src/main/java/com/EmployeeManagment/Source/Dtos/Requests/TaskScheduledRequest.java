package com.EmployeeManagment.Source.Dtos.Requests;


import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Date;
import java.util.UUID;


public  record TaskScheduledRequest(

        UUID taskInserted_id  ,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "UTC")
        Date beginning  ,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "UTC")
        Date end  ,
        boolean status ,
        int nbrPerson ,
        String type,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "UTC")
        Date dateUpdate

) {







}
