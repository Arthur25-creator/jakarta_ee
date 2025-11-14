package com.example.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Data
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "EMP_SEQ")
	@SequenceGenerator(
	    name = "EMP_SEQ",
	    sequenceName = "EMP_SEQ",
	    allocationSize = 1
	)
    private Long id;

    @NotBlank(message = "{employee.name.required}")
    @Column(length = 255) 
    private String name;

    @Min(18)
    private int age;
}
