package com.employee.manager.User.Domain;

import com.employee.manager.Document.Event.DocumentSaveEvent;
import com.employee.manager.User.Api.CandidateRequest;
import com.employee.manager.User.Api.CandidateResponse;
import com.employee.manager.Utils.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.List;
import java.util.UUID;




@Service
public class CandidateServiceImpl implements CandidateService {

    private final Logger log = LoggerFactory.getLogger("candidateService");

    private final CandidateRepository repo ;
    private final Utils utils ;
    private final ApplicationEventPublisher publisher ;
    private final CandidateMapper mapper ;

    public CandidateServiceImpl(CandidateRepository repo, Utils utils, ApplicationEventPublisher publisher, CandidateMapper mapper) {
        this.repo = repo;
        this.utils = utils;
        this.publisher = publisher;
        this.mapper = mapper;
    }


    @Override
    public CandidateResponse apply(
            CandidateRequest request,
            MultipartFile cv,
            MultipartFile photo

    ) throws IOException {



        this.log.info("{}" , request);

        String cvPath =  this.utils.saveFile(cv) ;
        String photoPath =  photo.getBytes().length > 10 ? this.utils.saveFile(photo) : null ;

        Candidate c = this.mapper.toEntity(request);

        c.setPhoto(photoPath);
        c.setTracking_id(UUID.randomUUID());
        c.setPassword(request.password());

        var result = this.repo.save(c) ;

        this.publisher.publishEvent(new DocumentSaveEvent(
                 request.infoFileCv().title() ,
                cvPath ,
                request.infoFileCv().type().name() ,
                request.infoFileCv().Description() ,
                result.getTracking_id()
        ));

        if(photoPath != null){
            this.publisher.publishEvent(new DocumentSaveEvent(
                    request.infoFilePhoto().title() ,
                    photoPath ,
                    request.infoFilePhoto().type().name() ,
                    request.infoFilePhoto().Description() ,
                    result.getTracking_id()
            ));
        }


        return  this.mapper.toResponse(result);
    }

    @Override
    public List<CandidateResponse> all() {
        return List.of();
    }

    @Override
    public CandidateResponse update(UUID tracking_id, CandidateRequest request) {
        return null;
    }
}
