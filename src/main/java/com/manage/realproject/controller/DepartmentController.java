package com.manage.realproject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.manage.realproject.requestandresponse.DepartmentRequest;
import com.manage.realproject.requestandresponse.DepartmentResponse;
import com.manage.realproject.service.DepartmentService;

@RestController
@RequestMapping("/department")
public class DepartmentController {
	@Autowired
	private DepartmentService departmentService;

	@GetMapping("/department")
	public ResponseEntity<Object> getAllDepartment() {
		try {
			List<DepartmentResponse> departmentList = departmentService.getAllDepartment();
			return new ResponseEntity<>(departmentList, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PostMapping("/create-and-update")
	public ResponseEntity<Object> createDepartment(@RequestBody DepartmentRequest departmentRequest) {
		try {
			departmentService.createDepartment(departmentRequest);
			  return ResponseEntity.status(HttpStatus.CREATED).build();
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@DeleteMapping("/department/{id}")
	public ResponseEntity<Object> deleteEmployee(@PathVariable("id") Long id) {
		try {
			departmentService.deleteDepartmentById(id);
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
}