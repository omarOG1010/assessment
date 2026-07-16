package com.challenge.api.service;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeModel;
import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private final Map<UUID, Employee> employees = new LinkedHashMap<>();

    public EmployeeService() {
        EmployeeModel employee = new EmployeeModel();
        employee.setFirstName("Omar");
        employee.setLastName("Elgohary");
        employee.setSalary(95_000);
        employee.setAge(23);
        employee.setJobTitle("Software Engineer");
        employee.setEmail("test@example.com");
        employee.setContractHireDate(Instant.now());
        createEmployee(employee);
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees.values());
    }

    public Optional<Employee> getEmployeeByUuid(UUID uuid) {
        return Optional.ofNullable(employees.get(uuid));
    }

    public Employee createEmployee(EmployeeModel employee) {
        employee.setUuid(UUID.randomUUID());
        employee.setFullName(employee.getFirstName() + " " + employee.getLastName());
        employees.put(employee.getUuid(), employee);
        return employee;
    }
}
