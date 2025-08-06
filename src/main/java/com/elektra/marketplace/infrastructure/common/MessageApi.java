package com.elektra.marketplace.infrastructure.common;
public final class MessageApi {
    public static final String SUCCESS = "Operación Exitosa.";
    public static final String SUCCESS_ALT = "Operación exitosa";
    public static final String SUCCESS_NO_CONTENT = "Operacion Exitosa, no se encontro informacion.";
    public static final String WARNING_ADVICE = "Se recomienda el uso adecuado de la aplicación, " +
            "cualquier uso indebido será sancionado.";
    public static final String BAD_REQUEST = "Solicitud mal formada, favor de validar.";
    public static final String INTERNAL_SERVER_ERROR = "Problema interno en el servidor, favor de validar.";
    public static final String UNAUTHORIZED = "No autorizado, favor de validar.";
    public static final String NOT_FOUND = "Información no encontrada, favor de validar.";

    private MessageApi() {}
} 