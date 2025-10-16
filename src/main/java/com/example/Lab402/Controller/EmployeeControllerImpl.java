package com.example.Lab402.Controller;

import com.example.Lab402.Service.EmployeeService;
import com.example.Lab402.model.Employee;
import com.example.Lab402.model.EmployeeStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping ("/api/employees")
public class EmployeeControllerImpl implements EmployeeController {
    @Autowired
    private EmployeeService service;

    @Override
    public List<Employee> getAll() {
        return service.getAll();
    }

    @Override
            @GetMapping("/{id}")
    public Employee getById(@PathVariable  Long id) {
        return service.getById(id);
    }


    @Override
    @GetMapping            ("/status/{status}")
    public List<Employee> getByStatus(@PathVariable  EmployeeStatus status) {
        return service.getByStatus(status);
    }

    @GetMapping            ("/department/{department}")
    public List<Employee> getByDepartment(@PathVariable  String department) {
        return service.getByDepartment(department);
    }


}
