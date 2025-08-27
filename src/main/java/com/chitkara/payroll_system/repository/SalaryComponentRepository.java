package com.chitkara.payroll_system.repository;

import com.chitkara.payroll_system.entity.SalaryComponent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SalaryComponentRepository extends JpaRepository<SalaryComponent, Long> {
}

