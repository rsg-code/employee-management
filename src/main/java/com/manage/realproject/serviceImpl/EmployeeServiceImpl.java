package com.manage.realproject.serviceImpl;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.persistence.EntityManager;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.manage.realproject.constants.enums.Month;
import com.manage.realproject.constants.enums.MonthEnum;
import com.manage.realproject.constants.enums.StatusEnum;
import com.manage.realproject.constants.model.Employee;
import com.manage.realproject.constants.model.Project;
import com.manage.realproject.helper.EmployeeHelper;
import com.manage.realproject.repository.EmployeeRepository;
import com.manage.realproject.repository.ProjectRepository;
import com.manage.realproject.requestandresponse.EmployeeRequest;
import com.manage.realproject.requestandresponse.EmployeeResponse;
import com.manage.realproject.requestandresponse.EmployeeStatusRequest;
import com.manage.realproject.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeRepository employeeRepository;

	@Autowired
	private EmployeeHelper employeeHelper;

	@Autowired
	private ProjectRepository projectRepository;

	@Autowired
	private EntityManager entityManager;

	@Override
	public List<EmployeeResponse> getAllEmployees(Integer pageNumber, Integer pageSize) {
		Pageable pageable = PageRequest.of(pageNumber, pageSize);
		Page<Employee> employeePage = employeeRepository.findAll(pageable);
		List<Employee> employeesList = employeePage.getContent();
		return employeesList.stream().map(employee -> EmployeeHelper.getEmployeeResponse(employee))
				.collect(Collectors.toList());
	}

	@Override
	public EmployeeResponse getEmployeeById(Long id) {
		Optional<Employee> employee = employeeRepository.findById(id);
		if (employee.isPresent()) {
			Employee employee2 = employee.get();
			return EmployeeHelper.getEmployeeResponse(employee2);
		}
		return null;
	}

	@Override
	public EmployeeResponse updateEmployee(Long id, EmployeeRequest employeeRequest) throws Exception {
		Employee employee = employeeHelper.updateEmployee(id, employeeRequest);
		employeeRepository.save(employee);
		EmployeeResponse employeeResponse = EmployeeHelper.getEmployeeResponse(employee);
		return employeeResponse;
	}

	@Override
	public void createEmployee(EmployeeRequest employeeRequest) {
		Employee employee = employeeHelper.getEntityFromRequest(employeeRequest);
		employeeRepository.save(employee);
	}

	@Override
	public void deleteById(Long id) {
		if (employeeRepository.findById(id).isPresent()) {
			employeeRepository.deleteById(id);
		}
	}

	@Override
	public List<EmployeeResponse> getAllEmployeesByDept(Long id) {
		List<Employee> employees = employeeRepository.findByDepartmentId(id);
		return employees.stream().map(EmployeeHelper::getEmployeeResponse).collect(Collectors.toList());
	}

	@Override
	public Long countEmployeesByDept(Long id) {
		return employeeRepository.CountEmployeesInDepartment(id);
	}

	@Override
	public EmployeeResponse updateEmployeestatus(EmployeeStatusRequest employeeStatusRequest) {
		Optional<Employee> EmployeeOptional = employeeRepository.findById(employeeStatusRequest.getId());
		if (EmployeeOptional.isPresent()) {
			Employee employee = EmployeeOptional.get();
			employee.setStatusEnum(employeeStatusRequest.getStatusEnum());
			employeeRepository.save(employee);
			EmployeeResponse employeeResponse = EmployeeHelper.getEmployeeResponse(employee);
			return employeeResponse;
		}
		return null;
	}

	@Override
	public EmployeeResponse updateEmployeeProject(Long empid, Long pid) {
		Optional<Employee> EmployeeOptional = employeeRepository.findById(empid);
		Optional<Project> projectOptional = projectRepository.findById(pid);
		if (EmployeeOptional.isPresent()) {
			Employee employee = EmployeeOptional.get();
			if (projectOptional.isPresent()) {
				Project project = projectOptional.get();
				project.setEmployee(employee);
				projectRepository.save(project);
			}
		}
		return null;
	}

	@Override
	public EmployeeResponse getAllEmployeeWithProjects(Long id) {
		Optional<Employee> employee = employeeRepository.findById(id);
		if (employee.isPresent()) {
			Employee employee2 = employee.get();
			EmployeeHelper.getEmployeeResponse(employee2);
		}
		return null;

	}

	@Override
	public List<EmployeeResponse> findOnlyActiveEmployeeWithDepartmentId(Long id) {
		List<Employee> employees = employeeRepository.findActiveEmployeesByDepartment(id);
		return employees.stream().map(EmployeeHelper::getEmployeeResponse).collect(Collectors.toList());
	}

//	@Override
//	public List<EmployeeResponse> getEmployeesFromThisMonthList() {
//		Calendar calendar = Calendar.getInstance();
//		Date todayDate1 = calendar.getTime();
//		calendar.set(Calendar.DAY_OF_MONTH, 1);
//		Date firstofmonth = calendar.getTime();
//		List<Employee> employees = employeeRepository.findEmployeeFromThisMonth(firstofmonth, todayDate1);
//		return employees.stream().map(EmployeeHelper::getEmployeeResponse).collect(Collectors.toList());
//	}
//
//	@Override
//	public List<EmployeeResponse> getEmployeesFromPreviousMonthList() {
//		Calendar cal = Calendar.getInstance();
//		cal.add(cal.MONTH, -1);
////		Date fom = cal.getTime();
//		cal.set(Calendar.DAY_OF_MONTH, 1);
//		Date firstDate = cal.getTime();
//		cal.set(Calendar.DATE, cal.getActualMaximum(Calendar.DATE));
//		Date lastDate = cal.getTime();
//		List<Employee> employees = employeeRepository.findEmployeeFromThisMonth(firstDate, lastDate);
//		return employees.stream().map(EmployeeHelper::getEmployeeResponse).collect(Collectors.toList());
//
//	}

	@Override
	public List<EmployeeResponse> getStudents(Date fromDate, Date toDate, String name) {
		List<Employee> employee = employeeRepository.findAll((Specification<Employee>) (root, cq, cb) -> {
			Predicate p = cb.conjunction();
			if (Objects.nonNull(fromDate) && Objects.nonNull(toDate) && fromDate.before(toDate)) {
				p = cb.and(p, cb.between(root.get("createdOn"), fromDate, toDate));
			}
			if (!StringUtils.isEmpty(name)) {
				p = cb.and(p, cb.like(root.get("name"), "%" + name + "%"));
			}
			return p;
		});
		return employee.stream().map(EmployeeHelper::getEmployeeResponse).collect(Collectors.toList());

	}

	@Override
	public List<EmployeeResponse> getAllFromCriteriaList(Date fromDate, Date toDate, String name, String email,
			StatusEnum statusEnum) {
		List<Employee> employees = employeeRepository.findAll(new Specification<Employee>() {

			public Predicate toPredicate(Root<Employee> root, CriteriaQuery<?> query, CriteriaBuilder cb) {
				Predicate p = cb.conjunction();
				if (Objects.nonNull(fromDate) && Objects.nonNull(toDate) && fromDate.before(toDate)) {
					p = cb.and(p, cb.between(root.get("createdOn"), fromDate, toDate));
				}
				if (!StringUtils.isEmpty(name)) {
					p = cb.and(p, cb.like(root.get("name"), "%" + name + "%"));
				}
				if (!StringUtils.isEmpty(email)) {
					p = cb.and(p, cb.like(root.get("email"), "%" + email + "%"));
				}
				return p;
			}
		});
		return employees.stream().map(EmployeeHelper::getEmployeeResponse).collect(Collectors.toList());
	}

	@Override
	public List<EmployeeResponse> getEmployeesFromMonths(Integer month) {
		Calendar cal = Calendar.getInstance();
		cal.set(Calendar.MONTH, month - 1);
		cal.set(Calendar.DAY_OF_MONTH, 1);
		Date firstDate = cal.getTime();

		cal.set(Calendar.DATE, cal.getActualMaximum(Calendar.DATE));
		Date lastDate = cal.getTime();
		List<Employee> employees = employeeRepository.findEmployeeFromThisMonth(firstDate, lastDate);
		return employees.stream().map(EmployeeHelper::getEmployeeResponse).collect(Collectors.toList());

	}

	@Override
	public Object getEmployeesFromThisMonth(String name) {
		Calendar calendar = Calendar.getInstance();
		Date todayDate1 = calendar.getTime();
		calendar.set(Calendar.DAY_OF_MONTH, 1);
		Date firstofmonth = calendar.getTime();
		List<Employee> employees = employeeRepository.findEmployeeFromThisMonth(firstofmonth, todayDate1);
		if (name != null) {
			Optional<Employee> namelist = employees.stream()
					.filter((employee) -> employee.getName().equalsIgnoreCase(name)).findFirst();
			Employee employee = namelist.get();
			return EmployeeHelper.getEmployeeResponse(employee);
		} else {
			return employees.stream().map(EmployeeHelper::getEmployeeResponse).collect(Collectors.toList());
		}
	}

	@Override
	public Object getEmployeesFromPreviousMonth(String name) {
		Calendar cal = Calendar.getInstance();
		cal.add(cal.MONTH, -1);
		Date fom = cal.getTime();
		cal.set(Calendar.DAY_OF_MONTH, 1);
		Date firstDate = cal.getTime();
		cal.set(Calendar.DATE, cal.getActualMaximum(Calendar.DATE));
		Date lastDate = cal.getTime();
		List<Employee> employees = employeeRepository.findEmployeeFromThisMonth(firstDate, lastDate);
		if (name != null) {
			Optional<Employee> namelist = employees.stream()
					.filter((employee) -> employee.getName().equalsIgnoreCase(name)).findFirst();
			Employee employee = namelist.get();
			return EmployeeHelper.getEmployeeResponse(employee);
		} else {
			return employees.stream().map(EmployeeHelper::getEmployeeResponse).collect(Collectors.toList());
		}
	}

	public Object mergingThisMonthAndPreviousMonth(MonthEnum monthEnum, String name) {
		Calendar cal = Calendar.getInstance();
		if (monthEnum.equals(MonthEnum.CURRENT_MONTH)) {
			Date todayDate1 = cal.getTime();
			cal.set(Calendar.DAY_OF_MONTH, 1);
			Date firstofmonth = cal.getTime();
			List<Employee> employees = employeeRepository.findEmployeeFromThisMonth(firstofmonth, todayDate1);
			if (name != null) {
				Optional<Employee> namelist = employees.stream()
						.filter((employee) -> employee.getName().equalsIgnoreCase(name)).findFirst();
				Employee employee = namelist.get();
				return EmployeeHelper.getEmployeeResponse(employee);
			} else {
				return employees.stream().map(EmployeeHelper::getEmployeeResponse).collect(Collectors.toList());
			}
		} else if (monthEnum.equals(MonthEnum.PREVIOUS_MONTH)) {
			cal.add(cal.MONTH, -1);
			Date fom = cal.getTime();
			cal.set(Calendar.DAY_OF_MONTH, 1);
			Date firstDate = cal.getTime();
			cal.set(Calendar.DATE, cal.getActualMaximum(Calendar.DATE));
			Date lastDate = cal.getTime();
			List<Employee> employees = employeeRepository.findEmployeeFromThisMonth(firstDate, lastDate);
			if (name != null) {
				Optional<Employee> namelist = employees.stream()
						.filter((employee) -> employee.getName().equalsIgnoreCase(name)).findFirst();
				Employee employee = namelist.get();
				return EmployeeHelper.getEmployeeResponse(employee);
			}
			else {
			return employees.stream().map(EmployeeHelper::getEmployeeResponse).collect(Collectors.toList());
			}
		}
		return null;
	}

	@Override
	public Object getWithMonthData(Month month) {
		Calendar cal = Calendar.getInstance();
		
			cal.set(Calendar.MONTH,month.getTypeCode());
			cal.set(Calendar.DAY_OF_MONTH, 1);
			Date firstDate = cal.getTime();

			cal.set(Calendar.DATE, cal.getActualMaximum(Calendar.DATE));
			Date lastDate = cal.getTime();
			List<Employee> employees = employeeRepository.findEmployeeFromThisMonth(firstDate, lastDate);
			return employees.stream().map(EmployeeHelper::getEmployeeResponse).collect(Collectors.toList());

		}

	}
//if (month.equals(MonthEnum.CURRENT_MONTH)) {
//Date todayDate1 = cal.getTime();
//cal.set(Calendar.DAY_OF_MONTH, 1);
//Date firstofmonth = cal.getTime();
//List<Employee> employees = employeeRepository.findEmployeeFromThisMonth(firstofmonth, todayDate1);
//if (name != null) {
//	Optional<Employee> namelist = employees.stream()
//			.filter((employee) -> employee.getName().equalsIgnoreCase(name)).findFirst();
//	Employee employee = namelist.get();
//	return EmployeeHelper.getEmployeeResponse(employee);
//} else {
//	return employees.stream().map(EmployeeHelper::getEmployeeResponse).collect(Collectors.toList());
//}
//} else if (month.equals(MonthEnum.PREVIOUS_MONTH)) {
//cal.add(cal.MONTH, -1);
//Date fom = cal.getTime();
//cal.set(Calendar.DAY_OF_MONTH, 1);
//Date firstDate = cal.getTime();
//cal.set(Calendar.DATE, cal.getActualMaximum(Calendar.DATE));
//Date lastDate = cal.getTime();
//List<Employee> employees = employeeRepository.findEmployeeFromThisMonth(firstDate, lastDate);
//if (name != null) {
//	Optional<Employee> namelist = employees.stream()
//			.filter((employee) -> employee.getName().equalsIgnoreCase(name)).findFirst();
//	Employee employee = namelist.get();
//	return EmployeeHelper.getEmployeeResponse(employee);
//}
//return employees.stream().map(EmployeeHelper::getEmployeeResponse).collect(Collectors.toList());
//
//}
//return null;
