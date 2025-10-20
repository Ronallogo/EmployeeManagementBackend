package com.employee.manager.Contract.Domain;

import com.employee.manager.Shared.CONTRACT_STATUS;
import com.employee.manager.Shared.CONTRACT_TYPE;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;


@Entity
@Data
@Table(
        name="contract" ,
        indexes = {
                @Index(name = "idx_contract_tracking_id" , columnList = "tracking_id"),
                @Index(name="idx_contract_employee_id" , columnList = "employee_id")
        }

)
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


    @Column(name="employee_id" , nullable = false)
    private  Long employee_id ;

    @Column(name="end_date")
    private LocalDate end ;

    @Column(name="document_path")
    private String documentPath ;

    @Enumerated(EnumType.STRING)
    private CONTRACT_STATUS  status ;
    @Enumerated(EnumType.STRING)
    private CONTRACT_TYPE  type ;
    @Column(name="reason_if_resiliation")
    private String reason_if_resiliation  = "no_resiliation";



}
