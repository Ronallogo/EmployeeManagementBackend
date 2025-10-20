package com.employee.manager.Skill.Domain;


import com.employee.manager.JobPosition.JobEvent.RequiredJobForSkillRequired;
import com.employee.manager.Skill.Api.SkillRequest;
import com.employee.manager.Skill.Api.SkillRequiredRequest;
import com.employee.manager.Skill.Api.SkillRequiredResponse;
import com.employee.manager.Skill.Api.SkillResponse;
import com.employee.manager.Skill.SkillEvent.ProvidedJobForSkillRequired;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;


@Service
public class SkillServiceImpl implements  SkillService {

    private final  CompletableFuture<ProvidedJobForSkillRequired> providedJobForSkillRequiredFuture  = new CompletableFuture<>() ;

    private  final SkillListenerImpl listeners ;
    private final ApplicationEventPublisher publisher ;
    private final SkillRepository skillRespository ;
    private final SkillRequiredRepository requiredRepository ;
    private final SkillMapper mapper ;
    private final  Logger log = LoggerFactory.getLogger("skillService");

    private final SkillRequiredMapper requiredMapper ;

    public SkillServiceImpl(SkillListenerImpl listeners, ApplicationEventPublisher publisher, SkillRepository skillRespository, SkillRequiredRepository requiredRepository, SkillMapper mapper  ,SkillRequiredMapper requiredMapper) {
       this.listeners = listeners;
        this.publisher = publisher;
        this.skillRespository = skillRespository;
        this.requiredRepository = requiredRepository;
        this.mapper = mapper;

        this.requiredMapper = requiredMapper;
    }

    @Override
    public SkillResponse registerSKill(SkillRequest request) {

        Skill s = this.mapper.toEntity(request) ;
        s.setTracking_id(UUID.randomUUID());
        var result = this.skillRespository.save(s) ;
        return this.mapper.toResponse(result);
    }

    @Override
    public List<SkillResponse> getAll() {
        return this.skillRespository.findAll()
                .stream().map(this.mapper::toResponse).toList();
    }

    @Override
    public void delete(UUID tracking_id) {

        var result = this.skillRespository.findByTrackingId(tracking_id)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.OK,"skill not found"));

        this.skillRespository.delete(result);


    }

    @Override
    public SkillResponse getSkill(UUID tracking_id) {

        var result = this.skillRespository.findByTrackingId(tracking_id)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.OK,"skill not found"));

        return  this.mapper.toResponse(result);
    }

    @Override
    public SkillResponse updateSkill(UUID tracking_id, SkillRequest request) {
        var result = this.skillRespository.findByTrackingId(tracking_id)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.OK,"skill not found"));

        result.setTitle(request.title());

        result = this.skillRespository.save(result) ;


        return  this.mapper.toResponse(result) ;
    }

    @Override
    public SkillRequiredResponse putSkillRequired(SkillRequiredRequest request) throws InterruptedException, ExecutionException {

        this.publisher.publishEvent(new RequiredJobForSkillRequired(
                request.job_tracking_id() , providedJobForSkillRequiredFuture));

        var provider =  providedJobForSkillRequiredFuture.get() ;

        log.info("{}" , provider);

        Skill skill = this.skillRespository.findByTrackingId(request.skill_tracking_id())
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND , "skill not found"));



        var requiredSkill = this.requiredMapper.toEntityOnCreation(request , provider , skill) ;

        requiredSkill.setTracking_id(UUID.randomUUID());
        var result  = this.requiredRepository.save(requiredSkill) ;


        return  this.requiredMapper.toResponseOnCreation(
                result ,
                skill.getTitle(),
                provider.job_name()
        );
    }

    @Override
    public  String  changeRequirementStatus(UUID tracking_id){
        var result = this.requiredRepository.findByTrackingId(tracking_id)
                .orElse(null) ;
        if(result == null) return "required_relation not found" ;
        result.setRequired(!result.isRequired());

        return "required_relation" ;
    }




}
