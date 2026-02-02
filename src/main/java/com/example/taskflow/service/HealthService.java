package com.example.taskflow.service;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
@PreAuthorize("hasRole('ADMIN')")
public class HealthService {
    public String getHealthStatus() {
        return "Taskflow API is running 🚀";
    }
}
