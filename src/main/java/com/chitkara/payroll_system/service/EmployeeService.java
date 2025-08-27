package com.chitkara.payroll_system.service;

import com.chitkara.payroll_system.entity.Department;
import com.chitkara.payroll_system.entity.Employee;
import com.chitkara.payroll_system.repository.DepartmentRepository;
import com.chitkara.payroll_system.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeService(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository){
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    public Employee addEmployee(Employee emp){
        Department dept = departmentRepository.findById(emp.getDepartment().getId())
                .orElseThrow(() -> new RuntimeException("Department not found"));
        emp.setDepartment(dept);
        return employeeRepository.save(emp);
    }

    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(Long id){
        return employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    public void deleteEmployee(Long id){
        employeeRepository.deleteById(id);
    }
}
