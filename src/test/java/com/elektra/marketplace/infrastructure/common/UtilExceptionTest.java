package com.elektra.marketplace.infrastructure.common;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.elektra.marketplace.domain.exception.ExceptionApi;
import com.elektra.marketplace.infrastructure.config.ApplicationConfig;

@ExtendWith(MockitoExtension.class)
class UtilExceptionTest {

    @Mock
    private ApplicationConfig appConfig;

    private UtilException utilException;

    @BeforeEach
    void setUp() {
        when(appConfig.getIdApi()).thenReturn("001");
        when(appConfig.getMicroserviceName()).thenReturn("marketplace");
        utilException = new UtilException(appConfig);
    }

    @Test
    @DisplayName("Should create NoAuthException")
    void shouldCreateNoAuthException() {
        // When
        ExceptionApi exception = utilException.getNoAuthException();

        // Then
        assertNotNull(exception);
        assertNotNull(exception.getCodigo());
        assertNotNull(exception.getMensaje());
        assertNotNull(exception.getAdvertencia());
    }

    @Test
    @DisplayName("Should create BadRequestException")
    void shouldCreateBadRequestException() {
        // When
        ExceptionApi exception = utilException.getBadRequestException();

        // Then
        assertNotNull(exception);
        assertNotNull(exception.getCodigo());
        assertNotNull(exception.getMensaje());
        assertNotNull(exception.getAdvertencia());
    }

    @Test
    @DisplayName("Should create NotFoundException")
    void shouldCreateNotFoundException() {
        // When
        ExceptionApi exception = utilException.getNotFoundException();

        // Then
        assertNotNull(exception);
        assertNotNull(exception.getCodigo());
        assertNotNull(exception.getMensaje());
        assertNotNull(exception.getAdvertencia());
    }

    @Test
    @DisplayName("Should create ServerException")
    void shouldCreateServerException() {
        // When
        ExceptionApi exception = utilException.getServerException();

        // Then
        assertNotNull(exception);
        assertNotNull(exception.getCodigo());
        assertNotNull(exception.getMensaje());
        assertNotNull(exception.getAdvertencia());
    }

    @Test
    @DisplayName("Should create NoContentException")
    void shouldCreateNoContentException() {
        // When
        ExceptionApi exception = utilException.getNoContentException();

        // Then
        assertNotNull(exception);
        assertNotNull(exception.getCodigo());
        assertNotNull(exception.getMensaje());
        assertNotNull(exception.getAdvertencia());
    }
} 