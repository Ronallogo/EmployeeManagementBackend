package com.employee.manager.User.Domain;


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

    @Column(name = "date_apply")
    private LocalDate date_apply ;

    public Candidate(String name, String surname, String email, String phone, String address, LocalDate birthday, LocalDate localDate) {
        this.setName(name);
        this.setSurname(surname);
        this.setDate_apply(localDate);
        this.setPhone(phone);
        this.setAddress(address);
        this.setBirthday(birthday);
        this.setEmail(email);

    }
}
