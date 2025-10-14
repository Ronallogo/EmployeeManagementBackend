package com.EmployeeManagment.Source.Models;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
public class Absence implements Serializable {
    @Id@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "UTC")
    private Date absence_day ;
    private String reason ;
    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee ;


    /////personalize constructor for creation
    public Absence(
            Date day ,
            String reason,
            Employee employee
    )
    {
        this.setAbsence_day(day);
        this.setReason(reason);
        this.setEmployee(employee);
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setAbsence_day(Date absence_day) {
        this.absence_day = absence_day;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }
}
