package com.EmployeeManagment.Source.Dtos.Requests;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.util.Date;
import java.util.UUID;

/**
 * this kind of class allow to receive some request where the entity is the child table
 * it will be used for creation updating
 *  */

public  record PayStubRequest(

        UUID tracking_id ,
        Integer amount ,
        Integer nbtTask  ,
        Integer bonus ,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "UTC")
        Date paymentDate


) {






}