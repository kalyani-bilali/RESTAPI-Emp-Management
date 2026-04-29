package com.nit.main.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.main.entity.Employee;
import com.nit.main.repository.EmployeeRepository;

@Service
public class EmployeeService implements IEmployeeService {
	
	@Autowired
	EmployeeRepository er;

	@Override
	public Employee saveEmployee(Employee e) {
		Employee save = er.save(e);
		return save;
	}

	@Override
	public List<Employee> getAllEmployees() {
		List<Employee> all = er.findAll();
		return all;
	}

	@Override
	public Optional<Employee> getEmployeeById(Long id) {
		Optional<Employee> byId = er.findById(id);
		return byId;
	}

	@Override
	public Employee updateEmployee(Long id, Employee e) {
		Optional<Employee> byId = er.findById(id);
		if(byId.isPresent()) {
			Employee existing = byId.get();
	        existing.setName(e.getName());
	        existing.setDepartment(e.getDepartment());
	        existing.setSalary(e.getSalary());
			return er.save(existing);
		}
		return null;
	}

	@Override
	public void deleteEmployee(Long id) {
		Optional<Employee> byId = er.findById(id);
		if(byId.isPresent()) {
			er.deleteById(id);
		}
		else {
			System.out.println(id+" is not present to delete!");
		}
	}

}
