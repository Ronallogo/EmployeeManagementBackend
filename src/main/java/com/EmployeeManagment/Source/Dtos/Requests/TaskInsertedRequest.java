package com.EmployeeManagment.Source.Dtos.Requests;


import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Date;
import java.util.UUID;


public  record TaskInsertedRequest(
        UUID tracking_id ,
        UUID Job_position_id ,

        UUID task_id ,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "UTC")
         Date date_insertion  ,
        Integer gain_task_post  ,
        String task_type  ,
        int nbrPerson

) {







}
