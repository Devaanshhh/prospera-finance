package com.prospera.finance.common.controller;

import com.prospera.finance.common.dto.HealthResponse;
import com.prospera.finance.common.service.HealthService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class HealthController {

    private final HealthService healthService;

    public HealthController(HealthService healthService) {
        this.healthService = healthService;
    }

    @GetMapping("/health")
    public HealthResponse getHealth() {
        return healthService.getHealthStatus();
    }
}