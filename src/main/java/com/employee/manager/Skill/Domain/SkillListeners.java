package com.employee.manager.Skill.Domain;


import com.employee.manager.Skill.SkillEvent.ProvidedJobForSkillRequired;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;


public interface SkillListeners {

    void ProvidedJobForSkillRequiredListener(CompletableFuture<ProvidedJobForSkillRequired> provider) ;


}
