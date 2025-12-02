package com.employmentmanangement.application.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.employmentmanangement.application.dto.EmploymentManagementdto;
import com.employmentmanangement.application.model.EmploymentManagement;

public interface EmploymentManagementService {
    ResponseEntity<EmploymentManagement> create(EmploymentManagementdto request);
    ResponseEntity<List<EmploymentManagement>> findAll();
    ResponseEntity<EmploymentManagement> findById(Long id);
    ResponseEntity<EmploymentManagement> update(Long id, EmploymentManagementdto request);
    ResponseEntity<Void> delete(Long id);
}
