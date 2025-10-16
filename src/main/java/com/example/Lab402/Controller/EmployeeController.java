package com.example.Lab402.Controller;

import com.example.Lab402.model.Employee;
import com.example.Lab402.model.EmployeeStatus;

import java.util.List;

public interface EmployeeController {
    List<Employee> getAll();
    Employee getById(Long id);
    List<Employee> getByStatus (EmployeeStatus status);

}
