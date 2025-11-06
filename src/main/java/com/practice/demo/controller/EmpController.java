package com.practice.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practice.demo.entity.Employee;
import com.practice.demo.service.EmpService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping("/emp")
public class EmpController {

	private EmpService service;

	@GetMapping
	@PreAuthorize("hasAnyRole('USER','ADMIN')")
	public ResponseEntity<List<Employee>> getAllEmp() {

		List<Employee> allEmp = service.getAllEmp();
		return ResponseEntity.ok(allEmp);
	}

	@GetMapping("/{id}")
	@PreAuthorize("hasAnyRole('USER','ADMIN')")
	public ResponseEntity<Employee> getEmpById(@PathVariable Long id) {

		Employee empById = service.getEmpById(id);
		if (empById != null) {
			return ResponseEntity.ok(empById);
		} else {
			return ResponseEntity.notFound().build();
		}

	}

	@PostMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Employee> addEmp(@RequestBody Employee employee) {
		Employee emp = service.addEmp(employee);
		return ResponseEntity.status(201).body(emp);
	}

	@PutMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Employee> updateEmp(@PathVariable Long id, @RequestBody Employee employee) {

		Employee updateEmp = service.updateEmp(id, employee);

		if (updateEmp != null) {
			return ResponseEntity.ok(updateEmp);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> deleteEmpById(@PathVariable Long id) {

		String deleteEmpById = service.deleteEmpById(id);

		if (deleteEmpById != null) {
			return ResponseEntity.ok(deleteEmpById);
		} else {
			return ResponseEntity.notFound().build();
		}

	}

}
