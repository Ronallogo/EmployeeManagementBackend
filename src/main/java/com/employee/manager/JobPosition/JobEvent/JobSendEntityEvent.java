package com.employee.manager.JobPosition.JobEvent;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public  record JobSendEntityEvent(
        UUID tracking_id ,
        CompletableFuture<JobSendEntityProvider> provider
){
}
