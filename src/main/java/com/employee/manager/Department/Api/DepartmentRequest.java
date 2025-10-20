package com.employee.manager.Department.Api;


import lombok.Builder;


public record DepartmentRequest(
        String title ,
        String description
) {
}
