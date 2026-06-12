package com.example.beanlifecycle;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
 * @SpringBootApplication contains:
 *
 * @Configuration
 * @EnableAutoConfiguration
 * @ComponentScan
 *
 * This is the starting point of Spring Boot.
 */
@SpringBootApplication
public class BeanLifecycleApplication {

    public static void main(String[] args) {

        /*
         * Starts Spring Container
         *
         * During startup:
         * 1. Scans Beans
         * 2. Creates Beans
         * 3. Injects Dependencies
         * 4. Executes @PostConstruct
         * 5. Starts Embedded Tomcat
         */
        SpringApplication.run(
                BeanLifecycleApplication.class,
                args
        );
    }
}