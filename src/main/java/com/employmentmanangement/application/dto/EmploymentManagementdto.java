package com.employmentmanangement.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmploymentManagementdto {
	
	private String firstName;
	private String middleName;
	private String lastName;
	private String designation;
	private String companyName;
	private String mobileNo;
	private String emailId;
}



