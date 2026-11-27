package com.example.demoApplication.repository;

import com.example.demoApplication.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    // O JpaRepository já nos dá os métodos findAll(), findById(), save() e deleteById() automaticamente!
}