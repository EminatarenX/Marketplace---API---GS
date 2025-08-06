package com.elektra.marketplace.domain.exception;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResponseError {
    private String codigo;
    private String mensaje;
    private String folio;
    private String info;
    private String advertencia;
    private String detalle;
    private List<String> detalles;
} 