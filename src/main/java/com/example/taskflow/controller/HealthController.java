package com.example.taskflow.controller;

import com.example.taskflow.service.HealthService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    public final HealthService healthService;
    public HealthController(HealthService healthService){
        this.healthService=healthService;
    }
    @GetMapping("/health")
    @PreAuthorize("hasRole('ADMIN')")
    public String health() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        System.out.println("AUTH = " + auth);
        System.out.println("AUTHORITIES = " + auth.getAuthorities());
        return healthService.getHealthStatus();
    }
}
