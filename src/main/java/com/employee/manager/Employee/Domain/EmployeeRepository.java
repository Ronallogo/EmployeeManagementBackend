package com.employee.manager.Employee.Domain;


import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee , Long> {


    @Query(value="SELECT * FROM employee WHERE tracking_id = :tracking_id" , nativeQuery=true)
    Optional<Employee> findByTrackingId(@Param("tracking_id") UUID  tracking_id) ;
}
