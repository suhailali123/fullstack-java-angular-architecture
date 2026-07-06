package com.test.ang.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.test.ang.entity.Employee;
import com.test.ang.exception.ResourceNotFoundException;
import com.test.ang.repositary.EmployeeRepositary;

@RestController
@CrossOrigin(origins = "http://localhost:4200") // Allow requests from your Angular app
public class EmployeeController {
	@Autowired
	private EmployeeRepositary employeeRepositary;
	
	@GetMapping("/employees")
	public List<Employee> getAllEmployees(){
		
		
		return employeeRepositary.findAll();
	}
	@PostMapping("/employees")
	public Employee createEmployee(@RequestBody Employee employee) {
		return employeeRepositary.save(employee);
	}
	@GetMapping("/employees/{id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable int id) {
		Employee emp=employeeRepositary.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee Not Found id :"+id));
	return ResponseEntity.ok(emp);
	}
	
	@PutMapping("/employees/{id}")
	public ResponseEntity<Employee> updateEmployeeBy(@PathVariable int id, @RequestBody Employee employee) {
		Employee emp=employeeRepositary.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee Not Found id :"+id));
	emp.setFirst_name(employee.getFirst_name());
	emp.setLast_name(employee.getLast_name());
	emp.setSalary(employee.getSalary());
		employeeRepositary.save(emp);
		return ResponseEntity.ok(emp);
	}
	@DeleteMapping("/employees/{id}")
	public ResponseEntity<Map<String,Boolean>> delete(@PathVariable int id) {
		
			Employee emp=employeeRepositary.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee Not Found id :"+id));
			employeeRepositary.delete(emp);
			Map<String, Boolean> response=new HashMap<String, Boolean>();
			response.put("delete", Boolean.TRUE);
			return ResponseEntity.ok(response);
	}
}
