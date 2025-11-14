package com.example.web;

import java.io.Serializable;
import java.util.List;

import com.example.model.Employee;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.client.WebTarget;
import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Named
@ViewScoped
public class EmployeeBean implements Serializable  {
	private static final long serialVersionUID = 1L;

    private Employee employee = new Employee(); // For form inputs
    private List<Employee> employees; // For holding list of employees from the API

    private static final String API_URL = "http://localhost:8080/EmployeeApp/api/employees";  // Base URL of your REST API
    
    @PostConstruct
    public void init() {
        loadEmployees();
    }

    // Method to save employee using the REST API (POST)
    public void save() {
        Client client = ClientBuilder.newClient();
        Response response = client.target(API_URL)  // Target the API's employee endpoint
                .request(MediaType.APPLICATION_JSON)  // Specify we are sending JSON
                .post(Entity.entity(employee, MediaType.APPLICATION_JSON)); // Send employee as JSON
        
        if (response.getStatus() == Response.Status.CREATED.getStatusCode()) {
            employee = new Employee(); // Reset the form after saving
            loadEmployees();
        }
        
        response.close();
        client.close();
    }

    // Method to fetch employees from the REST API (GET)
    public List<Employee> getEmployees() {
        if (employees == null) {
            loadEmployees(); // Load employees from API if not already loaded
        }
        return employees;
    }

    // Helper method to load employees from the API
    private void loadEmployees() {
        Client client = ClientBuilder.newClient();
        WebTarget target = client.target(API_URL);  // Point to the API's employee endpoint
        employees = target.request(MediaType.APPLICATION_JSON)  // Specify we want JSON
                          .get(new GenericType<List<Employee>>() {});  // Parse the response into a List of Employee objects
        client.close();
    }

    // Getters and setters
    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }
}
