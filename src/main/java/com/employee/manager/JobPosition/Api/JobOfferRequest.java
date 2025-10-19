package com.employee.manager.JobPosition.Api;

import java.time.LocalDate;
import java.util.UUID;

public record JobOfferRequest(

        String title ,
        UUID job_tracking_id ,
        String description
) {
}
