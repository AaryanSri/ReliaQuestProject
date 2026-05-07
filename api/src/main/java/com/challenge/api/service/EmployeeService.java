package com.challenge.api.service;

import com.challenge.api.model.CreateEmployeeRequest;
import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeModel;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EmployeeService {

    private final List<Employee> employees = new ArrayList<>(List.of(
            buildMockEmployee("Aaryan", "Sriva", 70000, 21, "Software Engineer", "sriva.aaryan@company.com"),
            buildMockEmployee("Bane", "Cross", 85000, 35, "Senior Software Engineer", "bane.cross@company.com"),
            buildMockEmployee("Miles", "Morales", 60000, 25, "Junior Software Developer", "miles.morales@company.com"),
            buildMockEmployee("Alice", "Williams", 90000, 40, "Engineering Manager", "alice.williams@company.com")));

    public List<Employee> getAllEmployees() {
        return employees;
    }

    public Employee getEmployeeByUuid(UUID uuid) {
        return employees.stream()
                .filter(e -> e.getUuid().equals(uuid))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Employee createEmployee(CreateEmployeeRequest request) {

        EmployeeModel employee = new EmployeeModel();
        employee.setUuid(UUID.randomUUID());
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setFullName(request.getFirstName() + " " + request.getLastName());
        employee.setSalary(request.getSalary());
        employee.setAge(request.getAge());
        employee.setJobTitle(request.getJobTitle());
        employee.setEmail(request.getEmail());
        employee.setContractHireDate(request.getContractHireDate());
        employee.setContractTerminationDate(request.getContractTerminationDate());
        employees.add(employee);
        return employee;
    }

    private Employee buildMockEmployee(
            String firstName, String lastName, int salary, int age, String jobTitle, String email) {

        EmployeeModel employee = new EmployeeModel();
        employee.setUuid(UUID.randomUUID());
        employee.setFirstName(firstName);
        employee.setLastName(lastName);
        employee.setFullName(firstName + " " + lastName);
        employee.setSalary(salary);
        employee.setAge(age);
        employee.setJobTitle(jobTitle);
        employee.setEmail(email);
        employee.setContractHireDate(Instant.now());
        employee.setContractTerminationDate(null);
        return employee;
    }
}
