package com.nfdeveloper.coupon_api.exceptions;

import com.nfdeveloper.coupon_api.exceptions.customizadas.EntidadeNaoEcontradaException;
import com.nfdeveloper.coupon_api.exceptions.customizadas.RegraNegocioException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class ApiExceptionHandlerTest {

    private ApiExceptionHandler exceptionHandler;
    private MockHttpServletRequest request;

    @BeforeEach
    void setUp() {
        exceptionHandler = new ApiExceptionHandler();
        request = new MockHttpServletRequest();
        request.setRequestURI("/test-uri");
        request.setMethod("GET");
    }

    @Test
    void regraNegocioException_DeveRetornarBadRequest() {
        String errorMessage = "Erro de regra de negócio";
        RegraNegocioException exception = new RegraNegocioException(errorMessage);

        ResponseEntity<MensagemError> response = exceptionHandler.regraNegocioException(exception, request);

        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, response.getHeaders().getContentType());
        
        MensagemError body = response.getBody();
        assertNotNull(body);
        assertEquals(errorMessage, body.getMessage());
        assertEquals(HttpStatus.BAD_REQUEST.value(), body.getStatus());
        assertEquals(HttpStatus.BAD_REQUEST.getReasonPhrase(), body.getStatusText());
        assertEquals("/test-uri", body.getPath());
        assertEquals("GET", body.getMethod());
    }

    @Test
    void entidadeNaoEcontradaException_DeveRetornarNotFound() {
        String errorMessage = "Entidade não encontrada";
        EntidadeNaoEcontradaException exception = new EntidadeNaoEcontradaException(errorMessage);

        ResponseEntity<MensagemError> response = exceptionHandler.entidadeNaoEcontradaException(exception, request);

        assertNotNull(response);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, response.getHeaders().getContentType());

        MensagemError body = response.getBody();
        assertNotNull(body);
        assertEquals(errorMessage, body.getMessage());
        assertEquals(HttpStatus.NOT_FOUND.value(), body.getStatus());
        assertEquals(HttpStatus.NOT_FOUND.getReasonPhrase(), body.getStatusText());
        assertEquals("/test-uri", body.getPath());
        assertEquals("GET", body.getMethod());
    }
}
