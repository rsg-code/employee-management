package com.manage.realproject.helper;

import java.util.Date;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.manage.realproject.constants.enums.StatusEnum;
import com.manage.realproject.constants.model.Employee;
import com.manage.realproject.repository.DepartmentRepository;
import com.manage.realproject.repository.EmployeeRepository;
import com.manage.realproject.requestandresponse.EmployeeRequest;
import com.manage.realproject.requestandresponse.EmployeeResponse;
import com.manage.realproject.service.DepartmentService;

@Component
public class EmployeeHelper {

	@Autowired
	EmployeeRepository employeeRepository;
	
	@Autowired
	ModelMapper modelMapper;

	@Autowired
	DepartmentService departmentService;

	@Autowired
	DepartmentRepository departmentRepository;

	public Employee getEntityFromRequest(EmployeeRequest employeeRequest) {
		Employee employee = new Employee();
		employee.setName(employeeRequest.getName());
		employee.setCreatedOn(new Date());
		employee.setEmail(employeeRequest.getEmail());
		employee.setDepartment(departmentRepository.findById(employeeRequest.getDepartmentId()).get());
		employee.setStatusEnum(StatusEnum.ACTIVE);
		return employee;
	}

	public Employee updateEmployee(Long id, EmployeeRequest employeeRequest) throws Exception {

		Employee employee = employeeRepository.findById(id).orElseThrow(() -> new Exception("Employees not found"));

		employee.setName(employeeRequest.getName());
		employee.setEmail(employeeRequest.getEmail());
		employee.setStatusEnum(StatusEnum.ACTIVE);
		return employee;
	}

	public EmployeeResponse convertEntityToResponse(Employee employee) {
		EmployeeResponse employeeResponse = new EmployeeResponse();
		employeeResponse.setId(employee.getId());
		employeeResponse.setName(employee.getName());
		employeeResponse.setEmail(employee.getEmail());
		employeeResponse.setDepartmentId(employee.getDepartment() != null ? employee.getDepartment().getId() : null);
		employeeResponse.setStatusEnum(employee.getStatusEnum());
		return employeeResponse;
	}

	public static EmployeeResponse getEmployeeResponse(Employee employee) {
		return EmployeeResponse.builder().id(employee.getId()).name(employee.getName()).email(employee.getEmail())
				.departmentId(employee.getDepartment() != null ? employee.getDepartment().getId() : null)
				.statusEnum(employee.getStatusEnum()).build();
	}

}
