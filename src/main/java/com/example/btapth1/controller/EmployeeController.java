package com.example.btapth1.controller;

import com.example.btapth1.dto.EmployeeResponseDTO;
import com.example.btapth1.entity.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EmployeeController {
    @GetMapping("/api/v1/employees")
    public List<EmployeeResponseDTO> getEmployees() {
        List<Employee> employees = List.of(
                new Employee(1L, "Nguyen Van An", 15000000.0),
                new Employee(2L, "Tran Thi Binh", 18000000.0),
                new Employee(3L, "Le Van Cuong", 20000000.0)
        );

        return employees.stream()
                .map(EmployeeResponseDTO::fromEntity)
                .toList();
    }
}
