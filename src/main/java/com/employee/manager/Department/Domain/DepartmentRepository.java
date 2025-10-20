package com.employee.manager.Department.Domain;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface DepartmentRepository  extends JpaRepository<Department , Long> {



    @Query(value= """
            SELECT * FROM department
            WHERE tracking_id = :tracking_id
            """ , nativeQuery = true)
    Optional<Department> findByTrackingId(@Param("tracking_id") UUID tracking_id) ;
}
