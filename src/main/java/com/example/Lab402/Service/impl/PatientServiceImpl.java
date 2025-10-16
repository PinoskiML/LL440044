package com.example.Lab402.Service.impl;

import com.example.Lab402.Service.PatientService;
import com.example.Lab402.model.EmployeeStatus;
import com.example.Lab402.model.Patient;
import com.example.Lab402.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {
    @Autowired
    private PatientRepository repository;

    @Override
    public List<Patient> getAll() {
        return List.of();
    }

    @Override
    public Patient getById(Long id) {
        return null;
    }

    @Override
    public List<Patient> getByDateRange(LocalDate start, LocalDate end) {
        return List.of();
    }

    @Override
    public List<Patient> getByAdmittedDoctorStatus(EmployeeStatus status) {
        return List.of();
    }
    /*@Override
    public List<Patient> getByEmployeeStatusOff() {
        // Implementation here
        return repository.findByAdmittedByStatusOff();
    }*/

    @Override
    public List<Patient> getByEmployeeDepartment(String department) {
        return repository.findByAdmittedByDepartment(department);
    }
    //public List<Patient>
}
