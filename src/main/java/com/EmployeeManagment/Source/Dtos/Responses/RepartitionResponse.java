package com.EmployeeManagment.Source.Dtos.Responses;


import java.util.UUID;

public  record RepartitionResponse(

        UUID tracking_id ,
        UUID employee_id ,
        String employee_name ,
        String employee_surname ,
        UUID task ,
        byte[] photo ,
        String function



){




}
