package com.chitkara.payroll_system.service;

import com.chitkara.payroll_system.entity.Employee;
import com.chitkara.payroll_system.entity.PayrollRun;
import com.chitkara.payroll_system.entity.EmployeeSalaryComponent;
import com.chitkara.payroll_system.repository.PayrollRunRepository;
import com.chitkara.payroll_system.repository.EmployeeSalaryComponentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PayrollService {

    private final PayrollRunRepository payrollRunRepository;
    private final EmployeeSalaryComponentRepository empSalaryCompRepo;

    public PayrollService(PayrollRunRepository payrollRunRepository,
                          EmployeeSalaryComponentRepository empSalaryCompRepo) {
        this.payrollRunRepository = payrollRunRepository;
        this.empSalaryCompRepo = empSalaryCompRepo;
    }

    public PayrollRun generatePayroll(Employee employee, LocalDate month) {
        List<EmployeeSalaryComponent> components = empSalaryCompRepo.findByEmployeeId(employee.getId());

        double totalSalary = components.stream()
                .mapToDouble(EmployeeSalaryComponent::getAmount)
                .sum();

        String breakdownJson = components.stream()
                .map(c -> "\"" + c.getSalaryComponent().getName() + "\":" + c.getAmount())
                .reduce("{", (a, b) -> a.equals("{") ? a + b : a + "," + b) + "}";

        PayrollRun payroll = PayrollRun.builder()
                .employee(employee)
                .month(month)
                .totalSalary(totalSalary)
                .salaryBreakdown(breakdownJson)
                .build();

        return payrollRunRepository.save(payroll);
    }

    public List<PayrollRun> getPayrollByEmployee(Long employeeId) {
        return payrollRunRepository.findByEmployeeId(employeeId);
    }
}
