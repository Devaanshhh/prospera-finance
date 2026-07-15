package com.prospera.finance.common.service;

import com.prospera.finance.common.dto.HealthResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class HealthService {

    public HealthResponse getHealthStatus() {

        return new HealthResponse(
                "UP",
                "Prospera",
                "1.0.0",
                "Backend is running successfully",
                LocalDateTime.now()
        );

    }
}