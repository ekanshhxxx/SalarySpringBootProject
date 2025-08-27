package com.chitkara.payroll_system.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "employee_salary_components")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeSalaryComponent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @ManyToOne
    @JoinColumn(name = "salary_component_id", nullable = false)
    private SalaryComponent salaryComponent;

    private Double amount;
}
