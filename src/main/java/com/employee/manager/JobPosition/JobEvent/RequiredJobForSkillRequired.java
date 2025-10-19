package com.employee.manager.JobPosition.JobEvent;

import com.employee.manager.Skill.SkillEvent.ProvidedJobForSkillRequired;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public record RequiredJobForSkillRequired(
        UUID tracking_id_job ,
        CompletableFuture<ProvidedJobForSkillRequired> responseFuture) {
}
