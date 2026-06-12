# Spring Boot Bean Lifecycle Demo

A beginner-friendly Spring Boot project that demonstrates the complete Bean Lifecycle using all major lifecycle customization mechanisms available in Spring.

---

# Objective

This project helps understand:

* Bean Creation
* Bean Initialization
* Dependency Injection
* Bean Lifecycle Hooks
* Bean Destruction
* Custom Initialization
* Custom Cleanup

---

# Concepts Covered

| Concept          | Description                     |
| ---------------- | ------------------------------- |
| Constructor      | Object creation                 |
| @PostConstruct   | Initialization callback         |
| InitializingBean | Spring initialization interface |
| initMethod       | Custom initialization method    |
| @PreDestroy      | Cleanup callback                |
| DisposableBean   | Spring cleanup interface        |
| destroyMethod    | Custom cleanup method           |

---

# Project Structure

```text
src/main/java

com.example.demo

│
├── DemoApplication.java
│
├── config
│   └── AppConfig.java
│
├── service
│   └── EmployeeService.java
│
└── controller
    └── EmployeeController.java
```

---

# Bean Lifecycle Overview

```text
Application Starts
        |
        V
Spring Creates Bean
        |
        V
Constructor
        |
        V
Dependency Injection
        |
        V
@PostConstruct
        |
        V
afterPropertiesSet()
        |
        V
initMethod()
        |
        V
Bean Ready
        |
        V
Application Running
        |
        V
@PreDestroy
        |
        V
destroy()
        |
        V
destroyMethod()
        |
        V
Bean Destroyed
```

---

# Startup Execution Order

When the application starts:

```text
1. Constructor Called

2. @PostConstruct Called

3. afterPropertiesSet() Called

4. custom initMethod() Called
```

---

# Shutdown Execution Order

When the application stops:

```text
5. @PreDestroy Called

6. DisposableBean destroy() Called

7. custom destroyMethod() Called
```

---

# Final Lifecycle Sequence

```text
STARTUP

Constructor
    ->
@PostConstruct
    ->
afterPropertiesSet()
    ->
initMethod()

---------------------------------

APPLICATION RUNNING

Business Methods Execute

---------------------------------

SHUTDOWN

@PreDestroy
    ->
destroy()
    ->
destroyMethod()
```

---

# Components Used

## EmployeeService

Responsible for:

* Demonstrating all lifecycle callbacks
* Containing business logic
* Showing initialization and destruction phases

---

## AppConfig

Responsible for:

* Manual Bean creation
* Registering custom initMethod
* Registering custom destroyMethod

---

## EmployeeController

Responsible for:

* Exposing REST endpoint
* Invoking service methods

Endpoint:

```http
GET /employee
```

Example:

```text
http://localhost:8080/employee
```

Response:

```text
Employee Found Successfully
```

---

# Annotations Explained

## @Service

Registers a class as a Spring Service Bean.

Example:

```java
@Service
public class EmployeeService {
}
```

---

## @Configuration

Marks a configuration class.

Example:

```java
@Configuration
public class AppConfig {
}
```

---

## @Bean

Registers a Bean manually.

Example:

```java
@Bean
public EmployeeService employeeService() {
    return new EmployeeService();
}
```

---

## @PostConstruct

Runs after Bean creation and dependency injection.

Example:

```java
@PostConstruct
public void init() {
}
```

---

## @PreDestroy

Runs before Bean destruction.

Example:

```java
@PreDestroy
public void cleanup() {
}
```

---

# Why Use @PostConstruct and @PreDestroy?

They are:

* Cleaner
* Easier to understand
* Industry standard
* Less tightly coupled to Spring

Preferred over:

```java
InitializingBean
DisposableBean
```

---

# Real World Example

Imagine a Restaurant.

### Opening Restaurant

```text
Create Chef
```

Equivalent:

```text
Constructor
```

---

### Preparing Kitchen

```text
Turn On Gas
Arrange Utensils
Prepare Ingredients
```

Equivalent:

```text
@PostConstruct
afterPropertiesSet()
initMethod()
```

---

### Serving Customers

```text
Chef Cooks Food
```

Equivalent:

```text
Business Methods
```

---

### Closing Restaurant

```text
Turn Off Gas
Clean Kitchen
Lock Restaurant
```

Equivalent:

```text
@PreDestroy
destroy()
destroyMethod()
```

---

# Interview Questions

## What is a Bean?

An object managed by the Spring Container.

---

## What is Bean Lifecycle?

The complete journey of a Bean from creation to destruction.

---

## What executes first?

Constructor.

---

## What executes after dependency injection?

@PostConstruct.

---

## What executes before Bean destruction?

@PreDestroy.

---

## Preferred Lifecycle Mechanism?

Initialization:

```java
@PostConstruct
```

Cleanup:

```java
@PreDestroy
```

---

# Key Takeaways

✅ Spring manages Bean creation and destruction

✅ Constructor is always the first lifecycle callback

✅ @PostConstruct is the preferred initialization mechanism

✅ @PreDestroy is the preferred cleanup mechanism

✅ initMethod and destroyMethod are useful for third-party classes

✅ Understanding lifecycle order is a common Spring interview topic

---

# Quick Revision

```text
Constructor
    ->
@PostConstruct
    ->
afterPropertiesSet()
    ->
initMethod()
    ->
Bean Ready
    ->
Business Logic
    ->
@PreDestroy
    ->
destroy()
    ->
destroyMethod()
```

This project covers the complete Bean Lifecycle customization flow in Spring Boot and serves as a foundation for advanced topics such as Bean Scopes, BeanPostProcessor, AOP, and Spring Container internals.
