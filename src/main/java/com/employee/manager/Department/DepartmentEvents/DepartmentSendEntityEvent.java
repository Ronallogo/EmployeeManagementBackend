package com.employee.manager.Department.DepartmentEvents;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public record DepartmentSendEntityEvent(
        UUID tracking_id ,
        CompletableFuture<DepartmentSenEntityProvider> provider
) {
}
