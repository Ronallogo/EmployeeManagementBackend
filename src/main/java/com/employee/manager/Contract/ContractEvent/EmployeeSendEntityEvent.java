package com.employee.manager.Contract.ContractEvent;

import java.util.UUID;

public record EmployeeSendEntityEvent(
        String name ,
        String surname ,
        String email ,
        UUID tracking_id ,
        Long id

) {
}
