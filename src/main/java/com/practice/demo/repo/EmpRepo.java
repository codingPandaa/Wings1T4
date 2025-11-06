package com.practice.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.demo.entity.Employee;

public interface EmpRepo extends JpaRepository<Employee, Long>{

}
