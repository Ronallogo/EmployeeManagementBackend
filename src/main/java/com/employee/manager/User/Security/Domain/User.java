package com.employee.manager.User.Security.Domain;


import com.employee.manager.Shared.BaseEntity;
import com.employee.manager.Shared.ROLE;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name="users" ,
        indexes = {
            @Index(name = "idx_users_tracking_id" , columnList = "tracking_id")
        } ,
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"email" , "phone"})
        })
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = false)
@EntityListeners(AuditingEntityListener.class)
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "user_type", discriminatorType = DiscriminatorType.STRING)
public class User extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;

    @Column(name = "tracking_id" , nullable = false , unique = true)
    private UUID tracking_id;

    @Column(nullable = false  , length = 75)
    private  String  name ;

    @Column(nullable = false , length = 75)
    private  String  surname ;

    @Column(nullable = false , length = 15)
    private  String phone ;

    @Column(name = "birthday" , nullable = false)
    private LocalDate birthday ;

    @Column(nullable = false , unique = true , length = 100)
    private  String email ;

    @Column(nullable = false)
    private  String password ;

    @Column(name = "address" , nullable = false)
    private String address  ;

    private boolean actif =  true;

    private boolean hired  = false ;


    @Enumerated(EnumType.STRING)
    private ROLE role ;

    @Column(name = "photo")
    private String photo;






}