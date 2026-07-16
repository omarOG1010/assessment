package com.challenge.api.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeModel;
import com.challenge.api.service.EmployeeService;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

class EmployeeControllerTest {

    private static final String API_KEY = "test-api-key";

    private EmployeeController controller;

    @BeforeEach
    void setUp() {
        controller = new EmployeeController(new EmployeeService(), API_KEY);
    }

    @Test
    void getsAllEmployees() {
        assertFalse(controller.getAllEmployees(API_KEY).isEmpty());
    }

    @Test
    void getsEmployeeByUuid() {
        Employee employee = controller.getAllEmployees(API_KEY).get(0);

        assertEquals(employee, controller.getEmployeeByUuid(employee.getUuid(), API_KEY));
    }

    @Test
    void createsEmployee() {
        EmployeeModel employee = new EmployeeModel();
        employee.setFirstName("Omar");
        employee.setLastName("Elgohary");

        Employee createdEmployee = controller.createEmployee(employee, API_KEY);

        assertNotNull(createdEmployee.getUuid());
        assertEquals("Omar Elgohary", createdEmployee.getFullName());
    }

    @Test
    void returnsNotFoundForUnknownUuid() {
        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class, () -> controller.getEmployeeByUuid(UUID.randomUUID(), API_KEY));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
    }

    @Test
    void rejectsInvalidApiKey() {
        ResponseStatusException exception =
                assertThrows(ResponseStatusException.class, () -> controller.getAllEmployees("wrong-key"));

        assertEquals(HttpStatus.UNAUTHORIZED, exception.getStatusCode());
    }

    @Test
    void rejectsEmployeeWithoutRequiredNames() {
        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class, () -> controller.createEmployee(new EmployeeModel(), API_KEY));

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
    }
}
