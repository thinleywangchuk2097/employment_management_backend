package com.employmentmanangement.application.serviceImpl;

import java.util.Date;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.employmentmanangement.application.dto.EmploymentManagementdto;
import com.employmentmanangement.application.model.EmploymentManagement;
import com.employmentmanangement.application.repository.EmploymentManagementRepository;
import com.employmentmanangement.application.service.EmploymentManagementService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmploymentManagementServiceImpl implements EmploymentManagementService {

    private final EmploymentManagementRepository repository;

    @Override
    public ResponseEntity<EmploymentManagement> create(EmploymentManagementdto request) {
        EmploymentManagement employee = EmploymentManagement.builder()
                .firstName(request.getFirstName())
                .middleName(request.getMiddleName())
                .lastName(request.getLastName())
                .designation(request.getDesignation())
                .companyName(request.getCompanyName())
                .mobileNo(request.getMobileNo())
                .emailId(request.getEmailId())
                .createdAt(new Date())
                .build();
        EmploymentManagement saved = repository.save(employee);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<List<EmploymentManagement>> findAll() {
        List<EmploymentManagement> all = repository.findAll();
        return ResponseEntity.ok(all);
    }

    @Override
    public ResponseEntity<EmploymentManagement> findById(Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<EmploymentManagement> update(Long id, EmploymentManagementdto request) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setFirstName(request.getFirstName());
                    existing.setMiddleName(request.getMiddleName());
                    existing.setLastName(request.getLastName());
                    existing.setDesignation(request.getDesignation());
                    existing.setCompanyName(request.getCompanyName());
                    existing.setMobileNo(request.getMobileNo());
                    existing.setEmailId(request.getEmailId());
                    existing.setUpdatedAt(new Date());
                    EmploymentManagement saved = repository.save(existing);
                    return ResponseEntity.ok(saved);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<Void> delete(Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
