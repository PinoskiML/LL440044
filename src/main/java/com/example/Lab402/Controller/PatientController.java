package com.example.Lab402.Controller;


import com.example.Lab402.model.EmployeeStatus;
import com.example.Lab402.model.Patient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

public interface PatientController {
    List<Patient> getAll();
    Patient getById(Long id);
    List<Patient> getByDateRange(String start, String end);   // String que vamos transformar a fechas
    List<Patient> getByEmployeeDepartment (String department);
    List<Patient> getByEmployeeStatusOff();

    @GetMapping("/status/{status}")
    List<Patient> getByEmployeeStatusOff(EmployeeStatus status);
}
