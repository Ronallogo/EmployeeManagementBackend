package com.employee.manager.Skill.Api;

import java.util.UUID;

public  record SkillRequiredResponse(
        UUID job_tracking_id ,
        String job_name ,
        String description ,
        String skill_name ,
        UUID skill_tracking_id ,
        UUID tracking_id

) {
}
