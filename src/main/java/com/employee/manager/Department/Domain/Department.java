package com.employee.manager.Department.Domain;


import com.employee.manager.Shared.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(
        name = "department" ,
        indexes = {
                @Index(name="idx_department_tracking_id" , columnList ="tracking_id" ) ,
                @Index(name = "idx_department_title"  , columnList = "title")
        }
)
public class Department  extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
    @Column(nullable = false , updatable = false)
    private UUID tracking_id ;
    @Column(length = 100 , nullable = false)
    private String title ;
    @Column
    private String description ;

    public Department(String title, String description) {
        this.title  = title ;
        this.description = description ;
    }
}
