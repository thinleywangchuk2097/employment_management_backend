package com.employmentmanangement.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.employmentmanangement.application.model.EmploymentManagement;

@Repository
public interface EmploymentManagementRepository extends JpaRepository<EmploymentManagement, Long> {

}
