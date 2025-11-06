package com.practice.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.practice.demo.entity.Employee;
import com.practice.demo.repo.EmpRepo;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class EmpService {

	private EmpRepo repo;

	public List<Employee> getAllEmp() {
		return repo.findAll();
	}

	public Employee getEmpById(Long id) {
		return repo.findById(id).orElseThrow(() -> new RuntimeException("------> employee not found with id: " + id));
	}

	public Employee addEmp(Employee employee) {
		return repo.save(employee);
	}

	public Employee updateEmp(Long id, Employee employee) {

		Employee existing = repo.findById(id)
				.orElseThrow(() -> new RuntimeException("------> employee not found with id: " + id));
		if (existing != null) {
			existing.setName(employee.getName());
			existing.setDepartment(employee.getDepartment());
			existing.setSalary(employee.getSalary());
			return repo.save(existing);
		}
		return null;
	}

	public String deleteEmpById(Long id) {
		repo.deleteById(id);
		return "employee deleted successfully!";
	}

}
