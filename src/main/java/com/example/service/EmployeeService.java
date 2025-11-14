package com.example.service;

import java.util.ArrayList;
import java.util.List;

import com.example.model.Employee;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class EmployeeService {

	@PersistenceContext(unitName = "EmployeePU")  // Use @PersistenceContext to inject EntityManager
    private EntityManager em;

    // Create a new employee
    public void create(Employee employee) {
        em.persist(employee);
    }

    // List all employees
    public List<Employee> listAll() {
    	 try {
	        return em.createQuery("SELECT e FROM Employee e", Employee.class).getResultList();
	    } catch (Exception ex) {
	        ex.printStackTrace();
	        return new ArrayList<>();
	    }
    }
}


