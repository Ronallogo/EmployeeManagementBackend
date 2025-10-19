package com.employee.manager.Skill.Domain;


import com.employee.manager.Skill.SkillEvent.ProvidedJobForSkillRequired;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
public class SkillListenerImpl implements SkillListeners {


    @Override
    @EventListener
    public void ProvidedJobForSkillRequiredListener(CompletableFuture<ProvidedJobForSkillRequired> provider) {

    }


}
