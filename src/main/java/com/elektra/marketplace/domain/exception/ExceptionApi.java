package com.elektra.marketplace.domain.exception;

import java.util.List;

import org.springframework.http.HttpStatus;

import lombok.Getter;

@Getter
public class ExceptionApi extends Exception {
    private final String info;
    private final HttpStatus httpStatus;
    private final String codigo;
    private final String mensaje;
    private final String advertencia;
    private final String detalle;
    private final List<String> detalles;

    public ExceptionApi(String idApi, String microserviceName, String infoUrl, HttpStatus httpStatus,
            String mensaje, String advertencia, List<String> detalles) {
        String statusValue = String.valueOf(httpStatus.value());
        this.info = infoUrl + "." + idApi + httpStatus.value();
        this.httpStatus = httpStatus;
        this.codigo = statusValue + "." + microserviceName + "." + idApi + statusValue;
        this.mensaje = mensaje;
        this.advertencia = advertencia;
        this.detalle = null;
        this.detalles = detalles;
    }

    public ExceptionApi(String idApi, String microserviceName, String infoUrl, HttpStatus httpStatus,
            String mensaje, String advertencia, String detalle) {
        String statusValue = String.valueOf(httpStatus.value());
        this.info = infoUrl + "." + idApi + httpStatus.value();
        this.httpStatus = httpStatus;
        this.codigo = statusValue + "." + microserviceName + "." + idApi + statusValue;
        this.mensaje = mensaje;
        this.advertencia = advertencia;
        this.detalle = detalle;
        this.detalles = null;
    }
}
