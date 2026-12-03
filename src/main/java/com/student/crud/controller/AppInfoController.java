package com.student.crud.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class AppInfoController {

    private static final String STUDENT_ID = "74025";
    private static final String APPLICATION_NAME = "First-Java-CRUD-REST";
    private static final String VERSION = "1.0.0";

    // GET /api/info -> public, no authentication required
    @GetMapping("/api/info")
    public Map<String, String> info() {
        return Map.of(
                "studentId", STUDENT_ID,
                "applicationName", APPLICATION_NAME,
                "version", VERSION
        );
    }
}
