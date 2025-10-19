package com.employee.manager.Skill.Api;

import java.util.UUID;

public  record SkillRequiredRequest(
        UUID job_tracking_id ,
        UUID skill_tracking_id ,
         String description
) {
}
