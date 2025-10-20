package com.employee.manager.Department.Api;

import java.util.UUID;

public record DepartmentResponse(
        UUID tracking_id ,
        String title ,
        String description
) {
}
