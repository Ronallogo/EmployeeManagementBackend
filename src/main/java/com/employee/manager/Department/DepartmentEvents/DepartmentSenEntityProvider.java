package com.employee.manager.Department.DepartmentEvents;

import java.util.UUID;

public record DepartmentSenEntityProvider(
        Long id ,
        String name ,
        String description ,
        UUID tracking_id
) {
}
