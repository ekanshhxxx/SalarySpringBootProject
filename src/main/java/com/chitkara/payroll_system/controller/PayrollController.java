package com.chitkara.payroll_system.controller;

import com.chitkara.payroll_system.entity.Employee;
import com.chitkara.payroll_system.entity.PayrollRun;
import com.chitkara.payroll_system.service.EmployeeService;
import com.chitkara.payroll_system.service.PayrollService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/payroll")
public class PayrollController {

    private final PayrollService payrollService;
    private final EmployeeService employeeService;

    public PayrollController(PayrollService payrollService, EmployeeService employeeService){
        this.payrollService = payrollService;
        this.employeeService = employeeService;
    }

    @PostMapping("/generate/{empId}")
    public PayrollRun generatePayroll(@PathVariable Long empId, @RequestParam String month){
        Employee employee = employeeService.getEmployeeById(empId);
        return payrollService.generatePayroll(employee, LocalDate.parse(month + "-01"));
    }

    @GetMapping("/{empId}")
    public List<PayrollRun> getPayroll(@PathVariable Long empId){
        return payrollService.getPayrollByEmployee(empId);
    }
}

