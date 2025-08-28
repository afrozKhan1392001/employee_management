package com.enterprise.application_eterprise1;

import java.util.Arrays;

public class EmployeeManager {
    private static Employees employees = new Employees();

    static {
        employees.addEmployee(new Employee("E001", "Afroz", "Khan", "afroz.khan@example.com", "Backend Developer"));
        employees.addEmployee(new Employee("E002", "Priya", "Sharma", "priya.sharma@example.com", "Cloud Architect"));
        employees.addEmployee(new Employee("E003", "Ravi", "Verma", "ravi.verma@example.com", "Full Stack Engineer"));
    }

    public static Employees getEmployees() {
        return employees;
    }
}