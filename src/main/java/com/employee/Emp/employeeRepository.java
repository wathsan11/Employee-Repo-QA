package com.employee.Emp;

import org.springframework.data.jpa.repository.JpaRepository;

public interface employeeRepository extends JpaRepository <Employee,Integer> {
}
