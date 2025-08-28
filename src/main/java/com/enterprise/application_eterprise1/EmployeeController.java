package com.enterprise.application_eterprise1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
public class EmployeeController {

    @GetMapping("/employees")
    public Map<String, Object> getEmployees() {
        Map<String, Object> response = new HashMap<>();
        response.put("Employees", EmployeeManager.getEmployees().getEmployeeList());
        return response;
    }

    @PostMapping("/employees")
    public String addEmployee(@RequestBody Employee newEmployee) {
        EmployeeManager.getEmployees().addEmployee(newEmployee);
        return "Employee added successfully.";
    }
}
