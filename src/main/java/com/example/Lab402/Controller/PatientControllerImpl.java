package com.example.Lab402.Controller;


import com.example.Lab402.Service.impl.PatientServiceImpl;
import com.example.Lab402.Service.PatientService;
import com.example.Lab402.model.EmployeeStatus;
import com.example.Lab402.model.Patient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping ("/api/patients")

public class PatientControllerImpl implements  PatientController{
    @Autowired
    private PatientService service;

    @Override

    @GetMapping ("/patients")
    public List<Patient> getAll() {
        return List.of();
    }

    @Override

    @GetMapping ("/{id}")
    public Patient getById(Long id) {
        return service.getById(id);
    }

    @Override
    @GetMapping ("/dob")
    public List<Patient> getByDateRange(String start, String end) {
        LocalDate startDate = LocalDate.parse(start);
        LocalDate endDate = LocalDate.parse(end);
        return service.getByDateRange(startDate, endDate);
    }


    @Override
    @GetMapping ("/department/{department}")
    public List<Patient> getByEmployeeDepartment(String department) {
        return List.of();
    }

    @Override
    public List<Patient> getByEmployeeStatusOff() {
        return List.of();
    }

    @GetMapping("/status/{status}")
    @Override
    public List<Patient> getByEmployeeStatusOff(EmployeeStatus status) {
        return service.getByAdmittedDoctorStatus(status);
    }
}
