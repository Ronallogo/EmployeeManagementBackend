package com.employee.manager.Department.Domain;


import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class ChiefDepartmentId {


    @Column(nullable = false , updatable = false)
    private Long department ;
    @Column(nullable = false , updatable = false)
    private Long employee ;
}
