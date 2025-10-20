package com.employee.manager.Contract.Domain;


import com.employee.manager.Contract.Api.ContractResponse;
import com.employee.manager.JobPosition.JobEvent.JobSendEntityProvider;
import com.employee.manager.User.UserEvents.EmployeeSendEntityProvided;
import org.springframework.stereotype.Component;

@Component
public class ContractMapper {

    public ContractResponse toResponse(
            Contract entity  ,
            EmployeeSendEntityProvided e_provider
           // JobSendEntityProvider j_provider

    ){
        return  ContractResponse.builder()

               // .tracking_id_job(en)

                .build();
    }
}
