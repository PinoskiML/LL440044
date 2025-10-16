package com.example.Lab402.Service;

import com.example.Lab402.model.EmployeeStatus;
import com.example.Lab402.model.Patient;
import java.time.LocalDate;
import java.util.List;

public interface PatientService {
    List<Patient> getAll();
    Patient getById(Long id);
    List<Patient> getByDateRange(LocalDate start, LocalDate end);
    List<Patient> getByEmployeeDepartment(String department);
    List<Patient> getByAdmittedDoctorStatus(EmployeeStatus status);
    //List<Patient> getByEmployeeStatusOff(); //d
}