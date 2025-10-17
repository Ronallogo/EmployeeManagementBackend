package com.employee.manager.JobPosition.Api;

import java.util.List;
import java.util.UUID;

public record JobPositionRequest(
        String title ,
        String description ,
        Float init_salary
) {
}
