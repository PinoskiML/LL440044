package com.example.Lab402.repository;


import com.example.Lab402.model.Employee;
import com.example.Lab402.model.EmployeeStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepostitory extends JpaRepository <Employee, Long> {
    //get doctor by status

    List<Employee> findByStatus(EmployeeStatus status);
    List<Employee> findByDepartment (String department);
    //select by status

    //
}
