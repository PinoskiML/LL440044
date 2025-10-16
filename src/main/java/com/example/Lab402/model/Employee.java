package com.example.Lab402.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Employee {
    @Id
    @Column(name= "employee_id")
    private  Long id;

    private String department;
    private String name;

    @Enumerated (EnumType.STRING)
    private  EmployeeStatus status;


}
