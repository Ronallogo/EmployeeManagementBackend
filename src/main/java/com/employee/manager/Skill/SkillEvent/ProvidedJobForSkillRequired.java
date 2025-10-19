package com.employee.manager.Skill.SkillEvent;

import java.util.UUID;

public record ProvidedJobForSkillRequired(
        UUID job_tracking_id ,
        String job_name ,
        Long job_id
) {
}
