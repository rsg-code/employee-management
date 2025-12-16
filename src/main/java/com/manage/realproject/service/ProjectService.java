package com.manage.realproject.service;

import java.util.List;

import com.manage.realproject.requestandresponse.ProjectRequest;
import com.manage.realproject.requestandresponse.ProjectResponse;

public interface ProjectService {

	void deleteProjectById(Long id);

	void createProject(ProjectRequest projectRequest);

	List<ProjectResponse> getAllEmployeeWithProjects(Long empid);

	List<ProjectResponse> getAllProject(Integer pageNumber, Integer pageSize);

}
