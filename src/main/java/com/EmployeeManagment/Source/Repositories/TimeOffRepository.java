package com.EmployeeManagment.Source.Repositories;


import com.EmployeeManagment.Source.Models.TimeOff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.repository.query.Param;

import java.util.List;

@EnableJpaRepositories
public interface TimeOffRepository extends JpaRepository<TimeOff, Long> {

   @Query("""
    SELECT t
    FROM TimeOff t
    JOIN FETCH t.timeOffApply a
    JOIN FETCH a.employee e
    WHERE e.name LIKE CONCAT('%', :keyword, '%')
       OR e.surname LIKE CONCAT('%', :keyword, '%')
    """)
List<TimeOff> search(@Param("keyword") String keyword);
   @Query("""
    SELECT t
    FROM TimeOff t
    JOIN FETCH t.timeOffApply a
    JOIN FETCH a.employee e
    WHERE  e.id = :keyword
    """)
   List<TimeOff> searchByIdEmployee(@Param("keyword") Long keyword);



}
