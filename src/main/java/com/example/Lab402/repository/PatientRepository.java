package com.example.Lab402.repository;


import com.example.Lab402.model.EmployeeStatus;
import com.example.Lab402.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository <Patient, Long> {

    //get patient   by date of birth range
    List<Patient> findByDateOfBirthBetween (LocalDate start, LocalDate end);



    //gett partients by admitting doctprs department
    List<Patient>  findByAdmittedByDepartment (String department);

    List<Patient>  findByAdmittedByStatus(EmployeeStatus status);



}
