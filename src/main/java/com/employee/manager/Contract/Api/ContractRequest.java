package com.employee.manager.Contract.Api;

import java.util.UUID;

public  record ContractRequest(
        UUID tracking_id_employee ,
        UUID tracking_job
) {
}
