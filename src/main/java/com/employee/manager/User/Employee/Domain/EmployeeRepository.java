package com.employee.manager.User.Employee.Domain;


import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.employee.manager.User.Security.Domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<User, Long> {


    @Query(value="SELECT * FROM  users WHERE tracking_id = :tracking_id AND hired = 'true'" , nativeQuery=true)
    Optional<User> findByTrackingId(@Param("tracking_id") UUID  tracking_id) ;

    @Query(value="""
        SELECT * FROM users WHERE hired = 'true' LIMIT 100
    """ , nativeQuery = true)
    List<Employee> findAllEmployeeLimit100() ;
}
