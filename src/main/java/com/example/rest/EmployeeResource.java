package com.example.rest;

import com.example.model.Employee;
import com.example.service.EmployeeService;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/employees")  // Base URI for employee-related API
public class EmployeeResource {

    @Inject
    private EmployeeService employeeService;  // Inject the existing EmployeeService

    // Get all employees (GET request)
    @GET
    @Produces(MediaType.APPLICATION_JSON)  // Response type is JSON
    public Response getEmployees() {
        List<Employee> employees = employeeService.listAll();  // Call the existing method
        return Response.ok(employees).build();  // Return the list of employees as JSON
    }

    // Create a new employee (POST request)
    @POST
    @Consumes(MediaType.APPLICATION_JSON)  // Accepts JSON payload
    @Produces(MediaType.APPLICATION_JSON)  // Returns a JSON response
    public Response createEmployee(Employee employee) {
        employeeService.create(employee);  // Call the existing create method
        return Response.status(Response.Status.CREATED)  // HTTP 201 Created
                .entity(employee)  // Return the created employee in the response
                .build();
    }
}
