package com.employee.manager.Contract;

import com.employee.manager.Shared.CONTRACT_STATUS;
import com.employee.manager.Shared.CONTRACT_TYPE;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import java.time.LocalDate;
import java.util.UUID;


@Entity
@Data
@Table(name="contract")
@AllArgsConstructor
@NoArgsConstructor
public class Contract {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;

    @Column(name = "tracking_id" , nullable = false , updatable = false)
    private UUID trackingId;

    @Column(name = "beginning_date"  , nullable = false)
    private LocalDate beginning ;

    @Column(name="end_date")
    private LocalDate end ;

    @Enumerated(EnumType.STRING)
    private CONTRACT_STATUS  status ;
    @Enumerated(EnumType.STRING)
    private CONTRACT_TYPE  type ;
    @Column(name="reason_if_resiliation")
    private String reason_if_resiliation ;



}
