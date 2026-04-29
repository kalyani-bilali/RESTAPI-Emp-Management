package com.nit.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.main.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
