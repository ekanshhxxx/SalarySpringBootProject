package com.chitkara.payroll_system.repository;

import com.chitkara.payroll_system.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
