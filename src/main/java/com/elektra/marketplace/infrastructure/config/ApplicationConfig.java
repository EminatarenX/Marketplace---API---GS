package com.elektra.marketplace.infrastructure.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.Data;

@Configuration
@ConfigurationProperties(prefix = "app")
@Data
public class ApplicationConfig {
    private String idApi;
    private String microserviceName;
    private String version;
    private boolean logTraceActive;
}
