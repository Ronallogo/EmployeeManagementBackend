package com.EmployeeManagment.Source.Dtos.Responses;

import jakarta.persistence.Column;
import jakarta.persistence.Lob;

import java.util.UUID;


public  record RepartitionResponseSearch(
        UUID tracking_id  ,
        UUID employee_id   ,
        String name  ,
        String surname  ,
        String email  ,
        String position ,
        @Lob
        @Column(name = "photo", columnDefinition = "MEDIUMBLOB")
        byte[] photo  ,
        UUID taskScheduled_id  ,
        String taskScheduled_name  ,
        boolean check_for_payement  ,
        String function

){





}
