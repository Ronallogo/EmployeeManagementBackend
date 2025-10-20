package com.employee.manager.User.UserEvents;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public record EmployeeSendEntityEvent(

        UUID employee_tracking_id ,
        CompletableFuture<EmployeeSendEntityProvided> future

) {
}
