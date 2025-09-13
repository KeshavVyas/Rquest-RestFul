package com.challenge.api.controller;


import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.challenge.api.service.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;


@WebMvcTest(EmployeeController.class)
public class EmployeeControllerTest {


    @Autowired
    private MockMvc mock_mvc;


    @MockBean
    private EmployeeService employee_service;


    @Autowired
    private ObjectMapper object_mapper;


    @Test
    public void testGetAllEmployees() throws Exception {
        mock_mvc.perform(get("/api/v1/employee"))
                .andExpect(status().isOk());
    }


    @Test
    public void testGetEmployeeByUuid() throws Exception {
        UUID test_uuid = UUID.randomUUID();
        
        mock_mvc.perform(get("/api/v1/employee/" + test_uuid))
                .andExpect(status().isOk());
    }


    @Test
    public void testCreateEmployee() throws Exception {
        String employee_json = "{\n" +
                "  \"first_name\": \"Test\",\n" +
                "  \"last_name\": \"User\",\n" +
                "  \"salary\": 55000,\n" +
                "  \"age\": 28,\n" +
                "  \"job_title\": \"Tester\",\n" +
                "  \"email\": \"test.user@company.com\"\n" +
                "}";

        mock_mvc.perform(post("/api/v1/employee")
                .contentType(MediaType.APPLICATION_JSON)
                .content(employee_json))
                .andExpect(status().isOk());
    }


    @Test
    public void testCreateEmployeeWithMissingFields() throws Exception {
        String employee_json = "{\n" +
                "  \"first_name\": \"Test\",\n" +
                "  \"last_name\": \"User\"\n" +
                "}";

        mock_mvc.perform(post("/api/v1/employee")
                .contentType(MediaType.APPLICATION_JSON)
                .content(employee_json))
                .andExpect(status().isOk());
    }


    @Test
    public void testGetAllEmployeesReturnsList() throws Exception {
        mock_mvc.perform(get("/api/v1/employee"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }


    @Test
    public void testGetEmployeeByUuidWithInvalidUuid() throws Exception {
        mock_mvc.perform(get("/api/v1/employee/invalid-uuid"))
                .andExpect(status().isBadRequest());
    }


}