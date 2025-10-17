package com.employee.manager.User.Employee.Domain;


import com.employee.manager.User.Security.Domain.User;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@AllArgsConstructor
@DiscriminatorValue("CANDIDATE")
@EqualsAndHashCode(callSuper = true)
@Entity
@Data
public class Candidate  extends User {

    @Column(name = "date_apply" , nullable = false)
    private LocalDate date_apply ;
}
