package com.example.btapth1.dto;

public class EmployeeResponseDTO {
    private Long id;
    private String fullName;
    private Double salary;

    public EmployeeResponseDTO(Long id, String fullName, Double salary) {
        this.id = id;
        this.fullName = fullName;
        this.salary = salary;
    }
    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public Double getSalary() {
        return salary;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public static EmployeeResponseDTO fromEntity(com.example.btapth1.entity.Employee employee) {
        return new EmployeeResponseDTO(
                employee.getId(),
                employee.getFullName(),
                employee.getSalary()
        );
    }
}
