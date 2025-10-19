package com.employee.manager.User.Employee.Domain;


import com.employee.manager.User.Security.Domain.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;


@EqualsAndHashCode(callSuper = true)
@Entity
@Data
@AllArgsConstructor
@DiscriminatorValue("EMPLOYEE")
public class Employee extends User {


    @Column(name="fired")
    private boolean fire  = false;


    public Employee(){}




    public Employee(String name, String surname, String email  ,  String address ) {
        this.setName(name);
        this.setSurname(surname);
        this.setEmail(email);

        this.setAddress(address);
    }

    public Employee(String name, String surname, String email,  String phone, String address) {
        this.setName(name);
        this.setSurname(surname);
        this.setEmail(email);

        this.setAddress(address);
        this.setPhone(phone);
    }

    public Employee(String name, String surname, String email, String phone, String address, LocalDate birthday) {
        this.setName(name);
        this.setSurname(surname);
        this.setEmail(email);
        this.setBirthday(birthday);
        this.setAddress(address);
        this.setPhone(phone);
    }
}
