package com.employmentmanangement.application.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.employmentmanangement.application.dto.EmploymentManagementdto;
import com.employmentmanangement.application.model.EmploymentManagement;
import com.employmentmanangement.application.service.EmploymentManagementService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/employee-management")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class EmploymentManagementController {

    private final EmploymentManagementService employmentManagementService;

    @PostMapping("/create")
    public ResponseEntity<EmploymentManagement> create(@RequestBody EmploymentManagementdto request) {
        return employmentManagementService.create(request);
    }

    @GetMapping("/get-all-employees")
    public ResponseEntity<List<EmploymentManagement>> findAll() {
        return employmentManagementService.findAll();
    }

    @GetMapping("get-employee/{id}")
    public ResponseEntity<EmploymentManagement> findById(@PathVariable Long id) {
        return employmentManagementService.findById(id);
    }

    @PutMapping("/update-employee/{id}")
    public ResponseEntity<EmploymentManagement> update(@PathVariable Long id, @RequestBody EmploymentManagementdto request) {
        return employmentManagementService.update(id, request);
    }

    @DeleteMapping("delete-employee/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return employmentManagementService.delete(id);
    }
}
