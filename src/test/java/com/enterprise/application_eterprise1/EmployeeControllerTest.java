package com.enterprise.application_eterprise1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;

@WebMvcTest(EmployeeController.class)
public class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @BeforeEach
    public void setup() {
        EmployeeManager.getEmployees().getEmployeeList().clear();
        EmployeeManager.getEmployees().addEmployee(new Employee("E001", "Afroz", "Khan", "afroz.khan@example.com", "Backend Developer"));
    }

    @Test
    public void testGetEmployees() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.Employees[0].employee_id").value("E001"))
                .andExpect(jsonPath("$.Employees[0].first_name").value("Afroz"))
                .andDo(print());
    }

    @Test
    public void testAddEmployee() throws Exception {
        String newEmployeeJson = """
        {
            "employee_id": "E002",
            "first_name": "Priya",
            "last_name": "Sharma",
            "email": "priya.sharma@example.com",
            "title": "Cloud Architect"
        }
        """;

        mockMvc.perform(MockMvcRequestBuilders.post("/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(newEmployeeJson))
                .andExpect(status().isOk())
                .andExpect(content().string("Employee added successfully."));
    }
}