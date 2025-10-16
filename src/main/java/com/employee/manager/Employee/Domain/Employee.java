package com.employee.manager.Employee.Domain;


import com.employee.manager.Shared.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.UUID;


@Entity
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Data
@Table(
        name = "employee",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"name", "surname", "email"})
        }
)
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "address", length = 100, nullable = false)
    private String address;

    @Column(name = "birthday")
    private LocalDate birthday;

    @Column(name = "email", length = 50, nullable = false)
    private String email;

    @Column(name = "name", length = 30, nullable = false)
    private String name;

    @Column(name = "phone", length = 15, nullable = false)
    private String phone;

    @Lob
    @Column(name = "photo")
    private byte[] photo;

    @Column(name = "surname", length = 30)
    private String surname;

    @Column(name = "tracking_id")
    private UUID trackingId;




    public Employee(String name, String surname, String email  ,  String address ) {
        this.name = name  ;
        this.surname = surname ;
        this.email = email ;

        this.address = address ;
    }

    public Employee(String name, String surname, String email,  String phone, String address) {
        this.name = name  ;
        this.surname = surname ;
        this.email = email ;

        this.address = address ;
        this.phone = phone ;
    }

    public Employee(String name, String surname, String email, String phone, String address, LocalDate birthday) {
        this.name = name  ;
        this.surname = surname ;
        this.email = email ;
        this.birthday = birthday ;
        this.address = address ;
        this.phone = phone ;
    }
}
