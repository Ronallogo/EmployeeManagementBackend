package com.employee.manager.Department.Domain;


import com.employee.manager.Shared.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Table(name = "chief_department")
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class ChiefDepartment extends BaseEntity {


    @EmbeddedId
    private ChiefDepartmentId id ;
    @Column(name = "is_chief")
    private boolean  isChief = true ;
}
