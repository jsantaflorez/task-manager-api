package com.example.taskmanager.controller;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller used only for testing global exception handling via Swagger.
 */
@RestController
public class TestExceptionController {

    @GetMapping("/test/illegal-argument")
    public void triggerIllegalArgument() {
        throw new IllegalArgumentException("Illegal argument: invalid test parameter");
    }

    @GetMapping("/test/database-error")
    public void triggerDatabaseError() {
        throw new DataIntegrityViolationException("Simulated database constraint violation");
    }

    @GetMapping("/test/unexpected-error")
    public void triggerUnexpectedError() {
        throw new RuntimeException("Unexpected internal error simulation");
    }
}
