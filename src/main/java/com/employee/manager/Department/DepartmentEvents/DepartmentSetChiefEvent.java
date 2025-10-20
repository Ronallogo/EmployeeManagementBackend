package com.employee.manager.Department.DepartmentEvents;

import java.util.UUID;

public record DepartmentSetChiefEvent(
        Long employee_id ,
        UUID department_id
) {
}
