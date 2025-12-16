package com.manage.realproject.requestandresponse;

import com.manage.realproject.constants.enums.StatusEnum;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@AllArgsConstructor
@Builder
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class EmployeeResponse {
	public EmployeeResponse() {
		// TODO Auto-generated constructor stub
	}

	Long id;

	String name;

	String email;

	Long departmentId;

	StatusEnum statusEnum;

	
}
