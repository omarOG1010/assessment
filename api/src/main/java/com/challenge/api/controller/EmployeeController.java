package com.challenge.api.controller;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeModel;
import com.challenge.api.service.EmployeeService;
import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/**
 * Fill in the missing aspects of this Spring Web REST Controller. Don't forget to add a Service layer.
 */
@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    private final EmployeeService employeeService;
    private final String apiKey;

    public EmployeeController(EmployeeService employeeService, @Value("${employee.api.key}") String apiKey) {
        this.employeeService = employeeService;
        this.apiKey = apiKey;
    }

    /**
     * @implNote Need not be concerned with an actual persistence layer. Generate mock Employee models as necessary.
     * @return One or more Employees.
     */
    @GetMapping
    public List<Employee> getAllEmployees(@RequestHeader(value = "X-API-Key", required = false) String providedApiKey) {
        requireValidApiKey(providedApiKey);
        return employeeService.getAllEmployees();
    }

    /**
     * @implNote Need not be concerned with an actual persistence layer. Generate mock Employee model as necessary.
     * @param uuid Employee UUID
     * @return Requested Employee if exists
     */
    @GetMapping("/{uuid}")
    public Employee getEmployeeByUuid(
            @PathVariable UUID uuid, @RequestHeader(value = "X-API-Key", required = false) String providedApiKey) {
        requireValidApiKey(providedApiKey);
        return employeeService
                .getEmployeeByUuid(uuid)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));
    }

    /**
     * @implNote Need not be concerned with an actual persistence layer.
     * @param requestBody Employee attributes
     * @return Newly created Employee
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Employee createEmployee(
            @RequestBody EmployeeModel requestBody,
            @RequestHeader(value = "X-API-Key", required = false) String providedApiKey) {
        requireValidApiKey(providedApiKey);
        requireValidEmployee(requestBody);
        return employeeService.createEmployee(requestBody);
    }

    private void requireValidApiKey(String providedApiKey) {
        if (!apiKey.equals(providedApiKey)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid API key");
        }
    }

    private void requireValidEmployee(EmployeeModel employee) {
        if (employee.getFirstName() == null
                || employee.getFirstName().isBlank()
                || employee.getLastName() == null
                || employee.getLastName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "First and last name are required");
        }
    }
}
