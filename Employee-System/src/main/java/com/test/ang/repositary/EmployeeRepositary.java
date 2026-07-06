package com.test.ang.repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import com.test.ang.entity.Employee;

public interface EmployeeRepositary extends JpaRepository<Employee, Integer> {

}
