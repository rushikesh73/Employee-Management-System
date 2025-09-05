package com.Employee.Repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Employee.Entity.Employee;

public interface EmpRepositary extends JpaRepository<Employee, Integer> {

}
