package com.nfdeveloper.coupon_api.exceptions;

import com.nfdeveloper.coupon_api.exceptions.customizadas.EntidadeNaoEcontradaException;
import com.nfdeveloper.coupon_api.exceptions.customizadas.RegraNegocioException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(RegraNegocioException.class)
    public ResponseEntity<MensagemError> regraNegocioException(
            RegraNegocioException ex,
            HttpServletRequest request
    ) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .contentType(MediaType.APPLICATION_JSON)
                .body(new MensagemError(request, HttpStatus.BAD_REQUEST, ex.getMessage()));
    }

    @ExceptionHandler(EntidadeNaoEcontradaException.class)
    public ResponseEntity<MensagemError> entidadeNaoEcontradaException(
            EntidadeNaoEcontradaException ex,
            HttpServletRequest request
    ) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .contentType(MediaType.APPLICATION_JSON)
                .body(new MensagemError(request, HttpStatus.NOT_FOUND, ex.getMessage()));
    }
}
