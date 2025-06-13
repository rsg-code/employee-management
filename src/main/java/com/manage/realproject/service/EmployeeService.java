package com.manage.realproject.service;

import java.util.Date;
import java.util.List;

import com.manage.realproject.constants.enums.Month;
import com.manage.realproject.constants.enums.MonthEnum;
import com.manage.realproject.constants.enums.StatusEnum;
import com.manage.realproject.requestandresponse.EmployeeRequest;
import com.manage.realproject.requestandresponse.EmployeeResponse;
import com.manage.realproject.requestandresponse.EmployeeStatusRequest;

public interface EmployeeService {

	void createEmployee(EmployeeRequest employeerequest);

	void deleteById(Long id);

	EmployeeResponse getEmployeeById(Long id);

	EmployeeResponse updateEmployee(Long id, EmployeeRequest employeeRequest) throws Exception;

	List<EmployeeResponse> getAllEmployeesByDept(Long id);

	EmployeeResponse getAllEmployeeWithProjects(Long id);

	Long countEmployeesByDept(Long id);

	EmployeeResponse updateEmployeestatus(EmployeeStatusRequest employeeStatusRequest);

	EmployeeResponse updateEmployeeProject(Long id, Long id1);

	List<EmployeeResponse> findOnlyActiveEmployeeWithDepartmentId(Long id);

	List<EmployeeResponse> getAllEmployees(Integer pageNumber, Integer pageSize);

//	List<EmployeeResponse> getEmployeesFromThisMonthList();
//
//	List<EmployeeResponse> getEmployeesFromPreviousMonthList();

	List<EmployeeResponse> getStudents(Date fromDate, Date toDate, String name);

	List<EmployeeResponse> getAllFromCriteriaList(Date fromDate, Date toDate, String name, String email,
			StatusEnum statusEnum);

	List<EmployeeResponse> getEmployeesFromMonths(Integer month);

	Object getEmployeesFromThisMonth(String name);

	Object getEmployeesFromPreviousMonth(String name);
	
	Object mergingThisMonthAndPreviousMonth(MonthEnum monthEnum,String name);
	

	Object getWithMonthData(Month month);

}