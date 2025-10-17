package com.employee.manager.JobPosition.Domain;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Repository
public interface JobPositionRepository  extends JpaRepository<JobPosition , Long> {


    @Query(value="SELECT * FROM  job_position  WHERE tracking_id = :tracking_id" , nativeQuery=true)
    Optional<JobPosition> findByTrackingId(@Param("tracking_id") UUID tracking_id) ;



    @Query(value="SELECT * FROM  job_position WHERE title ILIKE CONCAT('%', :title, '%')" , nativeQuery = true)
    List<JobPosition> searchByTitle(@Param("title") String title) ;
}
