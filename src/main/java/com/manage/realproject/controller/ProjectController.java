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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.manage.realproject.requestandresponse.ProjectRequest;
import com.manage.realproject.requestandresponse.ProjectResponse;
import com.manage.realproject.service.ProjectService;

@RestController
@RequestMapping("project")
public class ProjectController {

	@Autowired
	private ProjectService projectService;

	@GetMapping("/project")
	public ResponseEntity<Object> retrieveAllProject(
			@RequestParam(value = "pageNumber", defaultValue = "0", required = false) Integer pageNumber,
			@RequestParam(value = "pageSize", defaultValue = "2", required = false) Integer pageSize) {
		try {
			List<ProjectResponse> projectList = projectService.getAllProject(pageNumber,pageSize);
			return new ResponseEntity<>(projectList, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PostMapping("/create-and-update")
	public ResponseEntity<Object> createProject(@RequestBody ProjectRequest projectrequest) {
		try {
			projectService.createProject(projectrequest);
			return new ResponseEntity<>(HttpStatus.CREATED);
		} catch (Exception e) {
			return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@DeleteMapping("/project/{id}")
	public ResponseEntity<HttpStatus> deleteProject(@PathVariable("id") Long id) {
		try {
			projectService.deleteProjectById(id);
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}

//	6. List Of Projects assigned to an Employees
	@GetMapping("/employee-project")
	public ResponseEntity<Object> retrieveAllEmployeeWithProjects(@RequestParam Long empid) {
		try {
			List<ProjectResponse> projectList = projectService.getAllEmployeeWithProjects(empid);
			return new ResponseEntity<>(projectList, HttpStatus.OK);

		} catch (Exception e) {
			return new ResponseEntity<>(e.getStackTrace(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
}
