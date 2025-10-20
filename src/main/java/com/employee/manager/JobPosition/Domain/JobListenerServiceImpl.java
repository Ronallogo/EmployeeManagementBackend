package com.employee.manager.JobPosition.Domain;

import com.employee.manager.JobPosition.JobEvent.JobSendEntityEvent;
import com.employee.manager.JobPosition.JobEvent.JobSendEntityProvider;
import com.employee.manager.JobPosition.JobEvent.RequiredJobForSkillRequired;
import com.employee.manager.Skill.SkillEvent.ProvidedJobForSkillRequired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class JobListenerServiceImpl implements  JobListenerService{

    private final JobPositionRepository repo ;
    private final ApplicationEventPublisher publisher ;

    public JobListenerServiceImpl(JobPositionRepository repo, ApplicationEventPublisher publisher) {
        this.repo = repo;
        this.publisher = publisher;
    }

    @Override
    @EventListener
    public void JobRequiredForSkillRequired(RequiredJobForSkillRequired required) {
        var result =  this.repo.findByTrackingId(required.tracking_id_job())
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND , "job not found"));

        required.responseFuture().complete(
                new ProvidedJobForSkillRequired(
                        result.getTracking_id() ,
                        result.getTitle() ,
                        result.getId()
                )
        ) ;

    }

    @Override
    @EventListener
    public void JobEntityProvided(JobSendEntityEvent event) {
        var result =  this.repo.findByTrackingId(event.tracking_id())
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND , "job not found"));

        event.provider().complete(
            new JobSendEntityProvider(
                    result.getId() ,
                    result.getTitle(),
                    result.getDescription()
            )
        ) ;
    }
}
