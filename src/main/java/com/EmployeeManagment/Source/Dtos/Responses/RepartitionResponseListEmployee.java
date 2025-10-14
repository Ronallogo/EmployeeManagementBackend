package com.EmployeeManagment.Source.Dtos.Responses;


import java.util.List;
import java.util.UUID;

public  record RepartitionResponseListEmployee(

        List<EmployeeResponse> listEmployee  ,
         UUID taskScheduled_id ,
        String taskScheduled_name ,
        boolean status
) {



}
