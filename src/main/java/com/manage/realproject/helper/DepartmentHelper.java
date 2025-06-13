package com.manage.realproject.helper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.manage.realproject.constants.model.Department;
import com.manage.realproject.repository.DepartmentRepository;
import com.manage.realproject.requestandresponse.DepartmentRequest;
import com.manage.realproject.requestandresponse.DepartmentResponse;

@Component
public class DepartmentHelper {

	@Autowired
	DepartmentRepository departmentRepository;

	public Department getEntityFromRequest(DepartmentRequest departmentRequest) {

		Department department;

		if (departmentRequest.getId() != null && departmentRequest.getId() > 0) {
			department = departmentRepository.findById(departmentRequest.getId()).get();
		} else {
			department = new Department();
		}

		department.setName(departmentRequest.getName());
		department.setDescription(departmentRequest.getDescription());
		return department;
	}

	public static DepartmentResponse getDepartmentResponse(Department department) {
		return DepartmentResponse.builder()
				.id(department.getId())
				.name(department.getName())
				.description(department.getDescription())
				.build();
	}
}