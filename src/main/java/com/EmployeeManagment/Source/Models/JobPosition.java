package com.EmployeeManagment.Source.Models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.List;
import java.util.UUID;

/////this table position implementation
@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "Position", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"position_name", "position_description"})
})
public class JobPosition implements Serializable {
    @Id@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
    private UUID tracking_id  ;
    private String position_name ;
    private String position_description ;

    @JsonIgnore
    @OneToMany(mappedBy = "position", cascade = CascadeType.ALL)
    private List<TaskInserted> taskInsertedList ;

}
