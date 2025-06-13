package com.manage.realproject.controller;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.manage.realproject.constants.enums.Month;
import com.manage.realproject.constants.enums.MonthEnum;
import com.manage.realproject.requestandresponse.EmployeeRequest;
import com.manage.realproject.requestandresponse.EmployeeResponse;
import com.manage.realproject.requestandresponse.EmployeeStatusRequest;
import com.manage.realproject.service.EmployeeService;

import io.swagger.annotations.ApiOperation;

@RestController
@RequestMapping("/api")
public class EmployeeController {
	private static final String DATE_PATTERN = "yyyy-MM-dd";
	@Autowired
	private EmployeeService employeeService;

	@GetMapping("/employee")
	public ResponseEntity<Object> retrieveAllEmployee(
			@RequestParam(value = "pageNumber", defaultValue = "0", required = false) Integer pageNumber,
			@RequestParam(value = "pageSize", defaultValue = "2", required = false) Integer pageSize) {
		try {
			List<EmployeeResponse> employeesList = employeeService.getAllEmployees(pageNumber, pageSize);
			return new ResponseEntity<>(employeesList, HttpStatus.OK);

		} catch (Exception e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

//	. API For updating status of an Employee.s
	@PutMapping("/employee/status")
	public ResponseEntity<Object> updateEmployeeStatus(
			@Valid @RequestBody EmployeeStatusRequest employeeStatusRequest) {
		try {
			EmployeeResponse employeesList = employeeService.updateEmployeestatus(employeeStatusRequest);
			return new ResponseEntity<>(employeesList, HttpStatus.OK);

		} catch (Exception e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

//	5. Assign a project to Employee.
	@PutMapping("/employee/AssignProject")
	public ResponseEntity<Object> AssignProject(@RequestParam(required = false) Long empid,
			@RequestParam(required = false) Long projectid) {
		try {
			EmployeeResponse employeesList = employeeService.updateEmployeeProject(empid, projectid);
			return new ResponseEntity<>(employeesList, HttpStatus.OK);

		} catch (Exception e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

//	 List Of  Employees By Department.
	@GetMapping("/department-employee/{id}")
	public ResponseEntity<Object> retriveEmployeeByDepartmentID(@PathVariable("id") Long id) {
		try {
			List<EmployeeResponse> employeelist = employeeService.getAllEmployeesByDept(id);
			return new ResponseEntity<>(employeelist, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

//	 List Of Active Employees By Department.
	@GetMapping("/department-Active-employee/{id}")
	public ResponseEntity<Object> retriveActiveEmployeeByDepartmentID(@PathVariable("id") Long id) {
		try {
			List<EmployeeResponse> employeelist = employeeService.findOnlyActiveEmployeeWithDepartmentId(id);
			return new ResponseEntity<>(employeelist, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@ApiOperation("Count of No. of Employees within a department.")
	@GetMapping("/employees/department/{id}")
	public ResponseEntity<Object> countEmployeeByDepartmentID(@PathVariable("id") Long id) {
		try {
			Long employeelist = employeeService.countEmployeesByDept(id);
			return new ResponseEntity<>(employeelist, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	// get all employees by id
	@GetMapping("/employees/{id}")
	public ResponseEntity<Object> retriveEmployeeById(@PathVariable("id") Long id) {
		try {
			EmployeeResponse employees = employeeService.getEmployeeById(id);
			return new ResponseEntity<>(employees, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
		}
	}

	// create employee
	@PostMapping("/create")
	public ResponseEntity<Object> createEmployee(@RequestBody EmployeeRequest employeerequest) {
		try {
			employeeService.createEmployee(employeerequest);
			return new ResponseEntity<>(HttpStatus.CREATED);

		} catch (Exception e) {
			return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	// updateEmployee
	@PutMapping("/employee/{id}")
	public ResponseEntity<Object> updateEmployee(@PathVariable("id") Long id,
			@RequestBody EmployeeRequest employeeRequest) {
		try {
			EmployeeResponse employees = employeeService.updateEmployee(id, employeeRequest);
			return new ResponseEntity<>(employees, HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<>(e.getLocalizedMessage(), HttpStatus.NOT_FOUND);
		}
	}

	// deleteEmployee
	@DeleteMapping("/employee/{id}")
	public ResponseEntity<HttpStatus> deleteEmployee(@PathVariable("id") Long id) {
		try {
			employeeService.deleteById(id);
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	// get employees from this month
	/**
	 * author rohit
	 * 
	 * @param id
	 * @return
	 */


	@GetMapping("/employees/filterByMonth")
	@ApiOperation("get employees based on month")
	public ResponseEntity<Object> filterByMonth(@RequestParam MonthEnum monthEnum) {
		try {
			if (monthEnum.equals(MonthEnum.CURRENT_MONTH)) {
				return ResponseEntity.ok(employeeService.getEmployeesFromThisMonth(null));
			} else if (monthEnum.equals(MonthEnum.PREVIOUS_MONTH)) {
				return ResponseEntity.ok(employeeService.getEmployeesFromPreviousMonth(null));
			}
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build();
		}
		return ResponseEntity.noContent().build();
	}
	@ApiOperation("Employee with Criteria ")
	 @GetMapping("/employee/criteria")
	    public List<EmployeeResponse> getStudents(@RequestParam(required = false)
	                                        @DateTimeFormat(pattern = DATE_PATTERN) Date fromDate,
	                                        @RequestParam(required = false)
	                                        @DateTimeFormat(pattern = DATE_PATTERN) Date toDate,
	                                        @RequestParam(required = false) String name
	                                        ){
	        return employeeService.getStudents(fromDate, toDate, name);
	    }
	@GetMapping("/employees/withcriteria")
	@ApiOperation("get employees based on your requirement with criteria")
	public ResponseEntity<Object> filterWithCriteria(@RequestParam MonthEnum monthEnum) {
		try {
			if (monthEnum.equals(MonthEnum.CURRENT_MONTH)) {
				return ResponseEntity.ok(employeeService.getAllFromCriteriaList(null, null, null, null, null));
			} else if (monthEnum.equals(MonthEnum.PREVIOUS_MONTH)) {
				return ResponseEntity.ok(employeeService.getEmployeesFromPreviousMonth(null));
			}
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build();
		}
		return ResponseEntity.noContent().build();
	}
	
	@GetMapping("/employees/Months/{month}")
	@ApiOperation("get employees from month no ")
	public ResponseEntity<Object> getEmployeeFromMonthno(@PathVariable("month") Integer idInteger) {
		try {
			List<EmployeeResponse> employeesFromsMonth = employeeService.getEmployeesFromMonths(idInteger);
			return new ResponseEntity<>(employeesFromsMonth, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/employees/filterByMonthEmployee")
	@ApiOperation("get employee based on month and with name")
	public ResponseEntity<Object> filterByMonthForEmployee(@RequestParam MonthEnum monthEnum,
			@RequestParam(required = false) String name){
		try {
			if (monthEnum.equals(MonthEnum.CURRENT_MONTH)) {
				return ResponseEntity.ok(employeeService.getEmployeesFromThisMonth(name));}
			else if (monthEnum.equals(MonthEnum.PREVIOUS_MONTH)) {
				return ResponseEntity.ok(employeeService.getEmployeesFromPreviousMonth(name));}}
		catch (Exception e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.noContent().build();
	}
	
	@GetMapping("/employees/currentandpreviousinone")
	@ApiOperation("get employee based on month and with name")
	public ResponseEntity<Object> filterByMonthForEmployeeinone(@RequestParam MonthEnum monthEnum,
			@RequestParam(required = false) String name){
		try {
			return ResponseEntity.ok(employeeService.mergingThisMonthAndPreviousMonth(monthEnum, name));}
		catch (Exception e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/employees/filterByMonthWithEnum")
	@ApiOperation("get employee based on month with enum")
	public ResponseEntity<Object> filterByMonthForEmployeewithEnum(@RequestParam Month month){
		try {
			return ResponseEntity.ok(employeeService.getWithMonthData(month));}
		catch (Exception e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	
	}

