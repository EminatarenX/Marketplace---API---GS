package com.elektra.marketplace.application.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductResponse (
    String id,
    String name,
    String description,
    BigDecimal price,
    Integer stock,
    String category,
    LocalDateTime createdAt,
    LocalDateTime updatedAt,
    LocalDateTime deletedAt
){}
