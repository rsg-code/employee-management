package com.manage.realproject.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.manage.realproject.requestandresponse.DepartmentRequest;
import com.manage.realproject.requestandresponse.DepartmentResponse;

@Service
public interface DepartmentService {

	List<DepartmentResponse> getAllDepartment();

	void createDepartment(DepartmentRequest departmentRequest);

	void deleteDepartmentById(Long id);
	
//	page<DepartmentResponse> getAllDepartment2(Pageable pageable);

}