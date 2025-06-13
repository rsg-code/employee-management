package com.manage.realproject.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.manage.realproject.constants.model.Project;
import com.manage.realproject.helper.ProjectHelper;
import com.manage.realproject.repository.EmployeeRepository;
import com.manage.realproject.repository.ProjectRepository;
import com.manage.realproject.requestandresponse.ProjectRequest;
import com.manage.realproject.requestandresponse.ProjectResponse;
import com.manage.realproject.service.ProjectService;

@Service
public class ProjectServiceImpl implements ProjectService {

	@Autowired
	ProjectRepository projectRepository;

	@Autowired
	ProjectHelper projectHelper;

	@Autowired
	EmployeeRepository employeeRepository;
	
	@Autowired
	ModelMapper modelMapper;

	@Override
	public List<ProjectResponse> getAllProject(Integer pageNumber, Integer pageSize) {
		Pageable pageable = PageRequest.of(pageNumber, pageSize);
		Page<Project> pageableProject = projectRepository.findAll(pageable);
		List<Project> projectList = pageableProject.getContent();
		return projectList.stream().map(ProjectHelper::getResponseFromEntity).collect(Collectors.toList());
	}

	@Override
	public void createProject(ProjectRequest projectRequest) {
		Project project = projectHelper.getEntityFromRequest(projectRequest);
		projectRepository.save(project);

	}

	@Override
	public void deleteProjectById(Long id) {
		if (projectRepository.findById(id).isPresent())
			projectRepository.deleteById(id);
	}

	@Override
	public List<ProjectResponse> getAllEmployeeWithProjects(Long empid) {
		List<Project> projectList = projectRepository.findByEmployeeId(empid);
		return projectList.stream().map(ProjectHelper::getResponseFromEntity).collect(Collectors.toList());
	}
}
