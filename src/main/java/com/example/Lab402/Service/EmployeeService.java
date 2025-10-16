package com.example.Lab402.Service;

import com.example.Lab402.model.Employee;
import com.example.Lab402.model.EmployeeStatus;

import java.util.List;

public interface EmployeeService {
    List<Employee>  getAll();
    Employee getById(Long id);
    List<Employee> getByStatus(EmployeeStatus status);
    List<Employee> getByDepartment(String department);

}
