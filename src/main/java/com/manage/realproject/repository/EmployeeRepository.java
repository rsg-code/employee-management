package com.manage.realproject.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.manage.realproject.constants.model.Employee;
import com.manage.realproject.requestandresponse.EmployeeResponse;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long>,JpaSpecificationExecutor<Employee> {
//	@Query("SELECT e FROM Employee e WHERE e.department.id = :id")
//	List<Employee> findAllByDepartment(Long id);

	List<Employee> findByDepartmentId(Long id);

//	select * from ems.employee where department_id=1 && status="Active";
	@Query("SELECT e FROM Employee e WHERE e.department.id= :id and e.statusEnum='ACTIVE'")
	List<Employee> findActiveEmployeesByDepartment(Long id);

	@Query("SELECT COUNT(e.id) FROM Employee e WHERE e.department=:id")
	Long CountEmployeesInDepartment(Long id);
	
//	@Query(nativeQuery = true, value = "select * from feemanager.menu m where m.created_on between :startDate and :endDate")
	@Query("Select e FROM Employee e WHERE e.createdOn between :firstDate and :todayDate")
//	@Query(value = "Select * from ems.employee m where m.created_on between :firstDate and :todayDate", nativeQuery=true)
	List<Employee> findEmployeeFromThisMonth(@Param("firstDate") Date firstDate,@Param("todayDate") Date todayDate);

	EmployeeResponse findByName(String name);
//	@Query(value = "Select * from ems.employee m where m.created_on between :firstDate and :todayDate", nativeQuery=true)
//	List<Employee> findEmployeeFromThisMonth(@Param("firstDate") String firstDate,@Param("todayDate") String todayDate);
	
	
	//hii i am rohit
}