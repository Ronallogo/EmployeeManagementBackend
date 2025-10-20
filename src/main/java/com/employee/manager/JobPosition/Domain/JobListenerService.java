package com.employee.manager.JobPosition.Domain;


import com.employee.manager.JobPosition.JobEvent.JobSendEntityEvent;
import com.employee.manager.JobPosition.JobEvent.JobSendEntityProvider;
import com.employee.manager.JobPosition.JobEvent.RequiredJobForSkillRequired;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface JobListenerService {




    void JobRequiredForSkillRequired(RequiredJobForSkillRequired required) ;

    void JobEntityProvided(JobSendEntityEvent event) ;
}
