package com.EmployeeManagment.Source.Dtos.Requests;


public record MessageRequest(

        String tracking_id ,
        String content ,
        String sender ,
        String chatId  ,
        String receiver ,
        String type  ,
        String nature  ,
        String file_name ,
        String extension

) {







}


