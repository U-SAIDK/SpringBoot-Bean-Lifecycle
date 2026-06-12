package com.example.beanlifecycle.controller;

import com.example.beanlifecycle.service.EmployeeService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/*
 * REST API Controller
 */
@RestController
public class EmployeeController {

    /*
     * Constructor Injection
     *
     * Spring injects EmployeeService Bean.
     */
    private final EmployeeService employeeService;

    public EmployeeController(
            EmployeeService employeeService
    ) {

        this.employeeService = employeeService;
    }

    /*
     * Test Endpoint
     *
     * URL:
     * http://localhost:8080/employee
     */
    @GetMapping("/employee")
    public String getEmployee() {

        return employeeService.getEmployee();
    }
}