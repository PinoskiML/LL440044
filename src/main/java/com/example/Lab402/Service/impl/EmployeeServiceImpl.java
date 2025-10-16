package com.example.Lab402.Service.impl;


import com.example.Lab402.Service.EmployeeService;
import com.example.Lab402.model.Employee;
import com.example.Lab402.model.EmployeeStatus;
import com.example.Lab402.repository.EmployeeRepostitory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepostitory repostitory;

    @Override
    public List<Employee> getAll() {
        return repostitory.findAll();
    }


    public Employee getById(Long id) {
        return repostitory.findById(id).orElseThrow( ()-> new ResponseStatusException(HttpStatus.NOT_FOUND, " Employee not found"));
    }

    @Override
    public List<Employee> getByStatus(EmployeeStatus status) {
        return repostitory.findByStatus(status);
    }

    @Override
    public List<Employee> getByDepartment(String department) {
        return List.of();
    }


}
