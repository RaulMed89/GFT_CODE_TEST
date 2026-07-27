package com.gft.gft.infrastructure.controller.exception;

import com.gft.gft.domain.exception.PriceNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void handlesPriceNotFound() {
        ResponseEntity<ErrorGeneral> response =
                handler.handlePriceNotFound(new PriceNotFoundException());

        assertResponse(response, HttpStatus.NOT_FOUND, "No se encontró un precio aplicable");
    }

    @Test
    void handlesMissingParameter() {
        MissingServletRequestParameterException exception =
                new MissingServletRequestParameterException("productId", "Long");

        ResponseEntity<ErrorGeneral> response = handler.handleMissingParameter(exception);

        assertResponse(response, HttpStatus.BAD_REQUEST, "Parámetro obligatorio ausente: productId");
    }

    @Test
    void handlesInvalidParameterFormat() {
        MethodArgumentTypeMismatchException exception =
                mock(MethodArgumentTypeMismatchException.class);
        when(exception.getName()).thenReturn("applicationDate");

        ResponseEntity<ErrorGeneral> response = handler.handleTypeMismatch(exception);

        assertResponse(response, HttpStatus.BAD_REQUEST, "Formato inválido para el parámetro: applicationDate");
    }

    @Test
    void hidesUnexpectedExceptionDetails() {
        ResponseEntity<ErrorGeneral> response =
                handler.handleGlobalException(new RuntimeException("Detalle interno"));

        assertResponse(response, HttpStatus.INTERNAL_SERVER_ERROR, "Error interno del servidor");
    }

    private void assertResponse(
            ResponseEntity<ErrorGeneral> response,
            HttpStatus expectedStatus,
            String expectedMessage) {
        assertThat(response.getStatusCode()).isEqualTo(expectedStatus);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getMessage()).isEqualTo(expectedMessage);
    }
}
