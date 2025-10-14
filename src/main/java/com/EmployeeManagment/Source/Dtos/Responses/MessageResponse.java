package com.EmployeeManagment.Source.Dtos.Responses;

import java.sql.Blob;




public  record MessageResponse(
        Long id  ,

        Blob file ,
        String content ,
        String sender ,
        String chatId ,
        String receiver,
        String name ,
        String type ,
        String date ,
        String nature ,
        String extension ,
       boolean delete_for_sender  ,
       boolean delete_for_recipient


) {


  ;



}
