package com.example.beanlifecycle.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

/*
 * This class demonstrates EVERY lifecycle hook
 * available for a Spring Bean.
 *
 * We are intentionally using all lifecycle mechanisms
 * together for learning purposes.
 *
 * In real projects, usually @PostConstruct and
 * @PreDestroy are enough.
 */
public class EmployeeService
        implements InitializingBean, DisposableBean {

    /*
     * =========================================
     * STEP 1 : CONSTRUCTOR
     * =========================================
     *
     * Called when Spring creates the Bean.
     *
     * This is the FIRST lifecycle callback.
     */
    public EmployeeService() {

        System.out.println("\n1. Constructor Called");
    }

    /*
     * =========================================
     * STEP 2 : @PostConstruct
     * =========================================
     *
     * Runs after:
     * - Bean creation
     * - Dependency Injection
     *
     * Common uses:
     * - Load configuration
     * - Load startup data
     * - Initialize resources
     */
    @PostConstruct
    public void postConstructMethod() {

        System.out.println("2. @PostConstruct Called");
    }

    /*
     * =========================================
     * STEP 3 : InitializingBean
     * =========================================
     *
     * Spring automatically calls
     * afterPropertiesSet()
     *
     * Used for initialization logic.
     */
    @Override
    public void afterPropertiesSet() {

        System.out.println("3. afterPropertiesSet() Called");
    }

    /*
     * =========================================
     * BUSINESS METHOD
     * =========================================
     *
     * Normal application logic.
     */
    public String getEmployee() {

        return "Employee Found Successfully";
    }

    /*
     * =========================================
     * STEP 5 : @PreDestroy
     * =========================================
     *
     * Called before Bean destruction.
     *
     * Used for cleanup.
     */
    @PreDestroy
    public void preDestroyMethod() {

        System.out.println("5. @PreDestroy Called");
    }

    /*
     * =========================================
     * STEP 6 : DisposableBean
     * =========================================
     *
     * Spring automatically calls destroy()
     * before removing the Bean.
     */
    @Override
    public void destroy() {

        System.out.println("6. DisposableBean destroy() Called");
    }

    /*
     * =========================================
     * CUSTOM initMethod
     * =========================================
     *
     * Configured manually inside @Bean.
     *
     * Runs AFTER:
     * @PostConstruct
     * afterPropertiesSet()
     */
    public void customInitMethod() {

        System.out.println("4. custom initMethod() Called");
    }

    /*
     * =========================================
     * CUSTOM destroyMethod
     * =========================================
     *
     * Configured manually inside @Bean.
     *
     * Runs LAST during shutdown.
     */
    public void customDestroyMethod() {

        System.out.println("7. custom destroyMethod() Called");
    }
}