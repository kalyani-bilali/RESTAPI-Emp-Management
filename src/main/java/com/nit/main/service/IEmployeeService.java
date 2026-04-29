package com.nit.main.service;

import java.util.List;
import java.util.Optional;

import com.nit.main.entity.Employee;

public interface IEmployeeService {

	Employee saveEmployee(Employee e);

	List<Employee> getAllEmployees();

	Optional<Employee> getEmployeeById(Long id);

	Employee updateEmployee(Long id, Employee e);

	void deleteEmployee(Long id);

}
