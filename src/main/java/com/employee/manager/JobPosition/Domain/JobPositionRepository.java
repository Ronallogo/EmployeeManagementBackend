package com.employee.manager.JobPosition.Domain;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface JobPositionRepository  extends JpaRepository<JobPosition , Long> {
}
