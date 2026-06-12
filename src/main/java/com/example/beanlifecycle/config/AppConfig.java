package com.example.beanlifecycle.config;

import com.example.beanlifecycle.service.EmployeeService;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/*
 * @Configuration
 *
 * Tells Spring that this class contains
 * Bean definitions.
 */
@Configuration
public class AppConfig {

    /*
     * @Bean
     *
     * Creates and registers EmployeeService
     * inside Spring Container.
     *
     * initMethod:
     * Called after Bean initialization.
     *
     * destroyMethod:
     * Called before Bean removal.
     */
    @Bean(
            initMethod = "customInitMethod",
            destroyMethod = "customDestroyMethod"
    )
    public EmployeeService employeeService() {

        return new EmployeeService();
    }
}