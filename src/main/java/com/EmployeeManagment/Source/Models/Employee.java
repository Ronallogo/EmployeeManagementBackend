package com.EmployeeManagment.Source.Models;

import com.EmployeeManagment.Source.Position.Entity.Position;
import com.EmployeeManagment.Source.Security.entities.User;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.Date;
import java.util.List;


@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name = "Employee", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"name", "surname", "email"})
})
public class Employee  implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
    private String name ;
    private String surname ;
    private String email;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "UTC")
    private Date birthday ;
    private String phone ;
    private String address;
    @Lob
    @Column(name = "photo", columnDefinition = "MEDIUMBLOB")
    private byte[] photo;


    @ManyToOne
    @JoinColumn(name = "position_id", nullable = false)
    private Position position;

    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id" , unique = true)
    private User user;

    @JsonIgnore
    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<TimeOffApply> timeOffApplies;

    @JsonIgnore
    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Absence> absences;

    @JsonIgnore
    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<PayStub> payStubs;

    @JsonIgnore
    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Notification> notification;

    @JsonIgnore
    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Repartition> repartition;

    @JsonIgnore
    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Message>  messages;
    /////// constructor personalize for creation
    public Employee(
            String name ,
            String surname ,
            String email ,
            String address ,
            Date birthday ,
            String phone ,
            Position position
    ){
        this.setName(name);
        this.setSurname(surname);
        this.setBirthday(birthday);
        this.setEmail(email);
        this.setPhone(phone);
        this.setPosition(position);
        this.setAddress(address);

    }

    //////// constructor  personalize for updating
    public Employee(
            Long id,
            String name,
            String surname,
            String email,
            String address,
            Date birthday,
            String phone,
            Position p,
            byte[]photo
    ) {
        this.setId(id);
        this.setName(name);
        this.setSurname(surname);
        this.setBirthday(birthday);
        this.setEmail(email);
        this.setPhone(phone);
        this.setPosition(p);
        this.setAddress(address);
        this.setPosition(p);
        this.setPhoto(photo);

    }



    public Employee(
            Long id,
            String name,
            String surname,
            String email,
            String address,
            Date birthday,
            String phone,
            Position p

    ) {
        this.setId(id);
        this.setName(name);
        this.setSurname(surname);
        this.setBirthday(birthday);
        this.setEmail(email);
        this.setPhone(phone);
        this.setPosition(p);
        this.setAddress(address);
        this.setPosition(p);


    }



    public Employee(

            String name,
            String surname,
            String email,
            String address,
            Date birthday,
            String phone,
            Position p ,
            User user
    ) {

        this.setName(name);
        this.setSurname(surname);
        this.setBirthday(birthday);
        this.setEmail(email);
        this.setPhone(phone);
        this.setPosition(p);
        this.setAddress(address);
        this.setPosition(p);
        this.setUser(user);

    }

    public Employee(
            Long id,
            String name,
            String surname,
            String email,
            String address,
            Date birthday,
            String phone,
            Position p,
            User user
    ) {

        this.setId(id);
        this.setName(name);
        this.setSurname(surname);
        this.setBirthday(birthday);
        this.setEmail(email);
        this.setPhone(phone);
        this.setPosition(p);
        this.setAddress(address);
        this.setPosition(p);
        this.setUser(user);
    }

    public Employee(String name, String surname, String email, String address, Date birthday, String phone, Position p, User user, byte[] photo) {



        this.setId(id);
        this.setName(name);
        this.setSurname(surname);
        this.setBirthday(birthday);
        this.setEmail(email);
        this.setPhone(phone);
        this.setPosition(p);
        this.setAddress(address);
        this.setPosition(p);
        this.setUser(user);
        this.setPhoto(photo);
    }

    public Employee(Long id, String name, String surname, String email, String address, Date birthday, String phone, Position p, User user, byte[] photo) {

        this.setId(id);
        this.setName(name);
        this.setSurname(surname);
        this.setBirthday(birthday);
        this.setEmail(email);
        this.setPhone(phone);
        this.setPosition(p);
        this.setAddress(address);
        this.setPosition(p);
        this.setUser(user);
        this.setPhoto(photo);
    }


    @Override
    public String toString(){return "";}

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPhoto(byte[] photo) {
        this.photo = photo;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setTimeOffApplies(List<TimeOffApply> timeOffApplies) {
        this.timeOffApplies = timeOffApplies;
    }

    public void setAbsences(List<Absence> absences) {
        this.absences = absences;
    }

    public void setPayStubs(List<PayStub> payStubs) {
        this.payStubs = payStubs;
    }

    public void setNotification(List<Notification> notification) {
        this.notification = notification;
    }

    public void setRepartition(List<Repartition> repartition) {
        this.repartition = repartition;
    }

    public void setMessages(List<Message> messages) {
        this.messages = messages;
    }


    


}
