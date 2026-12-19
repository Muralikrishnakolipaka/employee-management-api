package com.example.employeemanagement.service;

import com.example.employeemanagement.model.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeServiceTest {

    private EmployeeService employeeService;

    @BeforeEach
    void setUp() {
        employeeService = new EmployeeService();
    }

    @Test
    void shouldCreateEmployee() {
        Employee employee = new Employee(
                null, "Murali Krishna",
                "murali@example.com", "DevOps"
        );

        Employee created = employeeService.createEmployee(employee);

        assertNotNull(created.id());
        assertEquals("Murali Krishna", created.name());
    }

    @Test
    void shouldGetEmployeeById() {
        Employee employee = new Employee(
                null, "Murali Krishna",
                "murali@example.com", "DevOps"
        );

        Employee created = employeeService.createEmployee(employee);

        Employee result = employeeService.getEmployeeById(created.id());

        assertEquals(created, result);
    }

    @Test
    void shouldDeleteEmployee() {
        Employee employee = new Employee(
                null, "Murali Krishna",
                "murali@example.com", "DevOps"
        );

        Employee created = employeeService.createEmployee(employee);

        boolean deleted = employeeService.deleteEmployee(created.id());

        assertTrue(deleted);
        assertNull(employeeService.getEmployeeById(created.id()));
    }
}
