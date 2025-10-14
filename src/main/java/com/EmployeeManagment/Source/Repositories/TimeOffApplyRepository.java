package com.EmployeeManagment.Source.Repositories;

import com.EmployeeManagment.Source.Models.TimeOffApply;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


@EnableJpaRepositories
public interface TimeOffApplyRepository extends JpaRepository<TimeOffApply , Long> {
}
