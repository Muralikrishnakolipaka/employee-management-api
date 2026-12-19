package com.example.employeemanagement.service;

import com.example.employeemanagement.model.Employee;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class EmployeeService {

    private final List<Employee> employees = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public List<Employee> getAllEmployees() {
        return employees;
    }

    public Employee getEmployeeById(Long id) {
        return employees.stream()
                .filter(employee -> employee.id().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Employee createEmployee(Employee employee) {
        Employee newEmployee = new Employee(
                idGenerator.incrementAndGet(),
                employee.name(),
                employee.email(),
                employee.department()
        );

        employees.add(newEmployee);
        return newEmployee;
    }

    public Employee updateEmployee(Long id, Employee employee) {
        Employee existingEmployee = getEmployeeById(id);

        if (existingEmployee == null) {
            return null;
        }

        Employee updatedEmployee = new Employee(
                id,
                employee.name(),
                employee.email(),
                employee.department()
        );

        employees.set(employees.indexOf(existingEmployee), updatedEmployee);
        return updatedEmployee;
    }

    public boolean deleteEmployee(Long id) {
        return employees.removeIf(employee -> employee.id().equals(id));
    }
}
