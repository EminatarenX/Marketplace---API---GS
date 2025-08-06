package com.elektra.marketplace.application.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {
    private String codigo;
    private String mensaje;
    private String folio;
    private String advertencia;
    private T data;
    private LocalDateTime timestamp;
} 