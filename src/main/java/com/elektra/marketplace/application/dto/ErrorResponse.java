package com.elektra.marketplace.application.dto;

import java.util.List;

public record ErrorResponse(
    String codigo,
    String mensaje,
    String folio,
    String info,
    String advertencia,
    String detalle,
    List<String> detalles
) {}
