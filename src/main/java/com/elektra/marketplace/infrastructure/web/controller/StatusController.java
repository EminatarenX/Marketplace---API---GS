package com.elektra.marketplace.infrastructure.web.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.elektra.marketplace.infrastructure.config.ApplicationConfig;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequiredArgsConstructor
public class StatusController {

    private final ApplicationConfig applicationConfig;

    @GetMapping("/status")
    public ResponseEntity<Map<String, Object>> getStatus() {
        log.info("Status endpoint called");
        
        Map<String, Object> status = new HashMap<>();
        status.put("status", "UP");
        status.put("microserviceName", applicationConfig.getMicroserviceName());
        status.put("version", applicationConfig.getVersion());
        status.put("idApi", applicationConfig.getIdApi());
        
        return ResponseEntity.ok(status);
    }
} 