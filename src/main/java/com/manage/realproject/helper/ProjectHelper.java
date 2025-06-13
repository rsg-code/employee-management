package com.manage.realproject.helper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.manage.realproject.constants.model.Project;
import com.manage.realproject.repository.ProjectRepository;
import com.manage.realproject.requestandresponse.ProjectRequest;
import com.manage.realproject.requestandresponse.ProjectResponse;

@Component
public class ProjectHelper {

	@Autowired
	ProjectRepository projectRepository;

	public Project getEntityFromRequest(ProjectRequest projectrequest) {
		Project project;
		if (projectrequest.getId() != null && projectrequest.getId() > 0) {
			project = projectRepository.findById(projectrequest.getId()).get();
		} else {
			project = new Project();
		}
		project.setProjectname(projectrequest.getProjectname());
		return project;
	}

//	public static ProjectResponse convertEntityToResponse(Project project) {
//		ProjectResponse projectResponse = new ProjectResponse();
//		projectResponse.setId(project.getId());
//		projectResponse.setProjectname(project.getProjectname());
//		return projectResponse;
//	}       use downward methods
	
	

	public static ProjectResponse getResponseFromEntity(Project project) {
		return ProjectResponse.builder()
				.id(project.getId())
				.projectname(project
				.getProjectname())
				.build();

	}

}
