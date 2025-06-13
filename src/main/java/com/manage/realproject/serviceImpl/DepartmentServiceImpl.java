package com.manage.realproject.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.manage.realproject.constants.model.Department;
import com.manage.realproject.helper.DepartmentHelper;
import com.manage.realproject.repository.DepartmentRepository;
import com.manage.realproject.requestandresponse.DepartmentRequest;
import com.manage.realproject.requestandresponse.DepartmentResponse;
import com.manage.realproject.service.DepartmentService;

@Service
public class DepartmentServiceImpl implements DepartmentService {

	@Autowired
	DepartmentRepository departmentRepository;

	@Autowired
	DepartmentHelper departmentHelper;

	@Override
	public List<DepartmentResponse> getAllDepartment() {
		List<Department> departmentList = departmentRepository.findAll();
		return departmentList.stream().map(DepartmentHelper::getDepartmentResponse).collect(Collectors.toList());
	}

	@Override
	public void createDepartment(DepartmentRequest departmentRequest) {
		Department saveEntityFromRequest = departmentHelper.getEntityFromRequest(departmentRequest);
		departmentRepository.save(saveEntityFromRequest);
	}

	@Override
	public void deleteDepartmentById(Long id) {
		if (departmentRepository.findById(id).isPresent()) {
			departmentRepository.deleteById(id);
		}
	}

}