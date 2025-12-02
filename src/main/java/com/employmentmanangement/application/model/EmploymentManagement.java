package com.employmentmanangement.application.model;

import java.util.Date;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "tbl_employment_management")
public class EmploymentManagement {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String firstName;
	
	@Column(nullable = true)
	private String middleName;
	
	@Column(nullable = true)
	private String lastName;
	
	@Column(nullable = true)
	private String designation;
	
	@Column(nullable = true)
	private String companyName;
	
	private String mobileNo;
	
	private String emailId;
	
	private Integer createdBy;
	
	private Date createdAt;
	
	private Integer updatedBy;
	
	private Date updatedAt;
}
