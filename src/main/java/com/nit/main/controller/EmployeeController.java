package com.nit.main.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.main.entity.Employee;
import com.nit.main.service.EmployeeService;

@RestController
@RequestMapping("/emp")
public class EmployeeController {
	
	@Autowired
	EmployeeService es;
	
	@PostMapping
	public Employee saveEmployee(@RequestBody Employee e) {
		return es.saveEmployee(e);
	}
	
	@GetMapping
	public List<Employee> getAllEmployee(){
		return es.getAllEmployees();
	}
	
	@GetMapping("/{id}")
	public Optional<Employee> getEmployeeById(@PathVariable Long id){
		return es.getEmployeeById(id);
	}
	
	@PutMapping("/{id}")
	public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee e) {
		return es.updateEmployee(id, e);
	}
	
	@DeleteMapping("/{id}")
	public void deleteById(@PathVariable Long id) {
		es.deleteEmployee(id);
	}

}
