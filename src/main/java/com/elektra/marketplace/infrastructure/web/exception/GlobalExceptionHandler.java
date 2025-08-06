package com.elektra.marketplace.infrastructure.web.exception;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.elektra.marketplace.domain.exception.ExceptionApi;
import com.elektra.marketplace.domain.exception.ProductNotFoundException;
import com.elektra.marketplace.domain.exception.ResponseError;
import com.elektra.marketplace.infrastructure.common.ConstantHeader;
import com.elektra.marketplace.infrastructure.common.UtilException;
import com.elektra.marketplace.infrastructure.common.UtilSession;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;

import jakarta.validation.ConstraintViolationException;
import jakarta.validation.ValidationException;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    private final ObjectWriter objectWriter;
    private final UtilException utilException;
    private final UtilSession utilSession;

    public GlobalExceptionHandler(ObjectMapper objectMapper, UtilException utilException, UtilSession utilSession) {
        this.objectWriter = objectMapper.writerFor(ValidationError.class);
        this.utilException = utilException;
        this.utilSession = utilSession;
    }

    @ExceptionHandler({ExceptionApi.class})
    public ResponseEntity<ResponseError> exceptionApiExceptionApi(ExceptionApi e) {
        String folio = utilSession.getRequestFolio();
        if (e.getHttpStatus() == HttpStatus.NO_CONTENT) {
            HttpHeaders headers = new HttpHeaders();
            headers.add(ConstantHeader.X_CODIGO, e.getCodigo());
            headers.add(ConstantHeader.X_MENSAJE, e.getMensaje());
            headers.add(ConstantHeader.X_FOLIO, folio);
            headers.add(ConstantHeader.X_INFO, e.getInfo());
            headers.add(ConstantHeader.X_DETALLE, e.getDetalle());
            return ResponseEntity.noContent().headers(headers).build();
        }
        ResponseError responseError = ResponseError.builder()
                .codigo(e.getCodigo())
                .mensaje(e.getMensaje())
                .folio(folio)
                .info(e.getInfo())
                .advertencia(e.getAdvertencia())
                .detalles(e.getDetalles())
                .build();
        return ResponseEntity.status(e.getHttpStatus()).body(responseError);
    }

    @ExceptionHandler({ProductNotFoundException.class})
    public ResponseEntity<ResponseError> productNotFoundException(ProductNotFoundException e) {
        log.info("ProductNotFoundException capturado con mensaje {}", e.getMessage());
        return exceptionApiExceptionApi(utilException.getNotFoundException());
    }

    @ExceptionHandler({Throwable.class, JsonMappingException.class, NumberFormatException.class,
            InvalidFormatException.class, IllegalArgumentException.class, IllegalStateException.class,
            MissingRequestHeaderException.class, ValidationException.class})
    public ResponseEntity<ResponseError> globalException(Throwable e) {
        log.info("Throwable with message >{}< and type >{}<", e.getMessage(), e.getClass().getSimpleName());
        log.info("Stack trace:", e);
        return exceptionApiExceptionApi(utilException.getBadRequestException());
    }

    @SneakyThrows
    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseError> methodArgumentNotValidException(MethodArgumentNotValidException ex) {
        String folio = utilSession.getRequestFolio();
        List<String> detalles = new ArrayList<>();
        
        ex.getFieldErrors().forEach(fieldError -> 
            detalles.add(fieldError.getField() + ": " + fieldError.getDefaultMessage())
        );
        
        ResponseError responseError = ResponseError.builder()
                .codigo(utilException.getBadRequestException().getCodigo())
                .mensaje(utilException.getBadRequestException().getMensaje())
                .folio(folio)
                .info(utilException.getBadRequestException().getInfo())
                .advertencia(utilException.getBadRequestException().getAdvertencia())
                .detalles(detalles)
                .build();
        
        log.info("Validation errors: {}", detalles);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseError);
    }

    @SneakyThrows
    @ExceptionHandler(value = ConstraintViolationException.class)
    public ResponseEntity<ResponseError> constraintViolationException(ConstraintViolationException ex) {
        String folio = utilSession.getRequestFolio();
        List<String> detalles = new ArrayList<>();
        
        ex.getConstraintViolations().forEach(constraintViolation ->
            detalles.add(constraintViolation.getPropertyPath().toString() + ": " + constraintViolation.getMessage())
        );
        
        ResponseError responseError = ResponseError.builder()
                .codigo(utilException.getBadRequestException().getCodigo())
                .mensaje(utilException.getBadRequestException().getMensaje())
                .folio(folio)
                .info(utilException.getBadRequestException().getInfo())
                .advertencia(utilException.getBadRequestException().getAdvertencia())
                .detalles(detalles)
                .build();
        
        log.info("Validation errors: {}", detalles);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseError);
    }

    @Setter
    public static class ValidationError {
        public String folio;
        public String exception;
        public List<FieldError> fieldErrors;
    }

    @Getter
    @AllArgsConstructor
    public static class FieldError {
        private String field;
        private String message;
        private Object valueRejected;
    }
} 