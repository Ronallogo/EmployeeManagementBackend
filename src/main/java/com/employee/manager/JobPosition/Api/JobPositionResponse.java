package com.employee.manager.JobPosition.Api;

import java.util.List;
import java.util.UUID;

public record JobPositionResponse(
        UUID tracking_id ,
        String title ,
        String description   ,
        Float init_salary



) {
}
