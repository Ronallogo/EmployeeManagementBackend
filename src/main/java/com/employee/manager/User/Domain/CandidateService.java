package com.employee.manager.User.Domain;

import com.employee.manager.User.Api.CandidateRequest;
import com.employee.manager.User.Api.CandidateResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

public interface CandidateService {





    CandidateResponse apply(
            CandidateRequest request,
            MultipartFile cv,
            MultipartFile photo

    ) throws IOException;

    List<CandidateResponse> all() ;

    CandidateResponse update(UUID tracking_id , CandidateRequest request) ;

}
