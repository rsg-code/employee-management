package com.manage.realproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.manage.realproject.constants.model.Department;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {
	
	

}