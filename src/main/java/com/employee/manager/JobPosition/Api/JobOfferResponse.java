package com.employee.manager.JobPosition.Api;

import java.time.LocalDateTime;
import java.util.UUID;

public record JobOfferResponse(
        String title ,
        String job_name ,
        UUID tracking_id ,
        UUID job_tracking_id ,
        LocalDateTime publication_date ,
        String description
) {
}
