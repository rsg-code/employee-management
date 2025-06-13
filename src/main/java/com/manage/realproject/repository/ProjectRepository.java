package com.manage.realproject.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.manage.realproject.constants.model.Project;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

	@Query("SELECT p from Project p where p.employee.id=:employeeId ")
	List<Project> getProjectsByEmployeeId(Long employeeId);

	List<Project> findByEmployeeId(Long employeeId);
	//hii i am akash
}
