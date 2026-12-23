package com.celebconfirm.celebrityservice.controllers;

import com.celebconfirm.celebrityservice.dtos.ErrorResponseDto;
import com.celebconfirm.celebrityservice.exceptions.BookingNotFoundException;
import com.celebconfirm.celebrityservice.exceptions.CategoryInUseException;
import com.celebconfirm.celebrityservice.exceptions.CategoryNotFoundException;
import com.celebconfirm.celebrityservice.exceptions.CelebrityNotFoundException;
import com.celebconfirm.celebrityservice.exceptions.DuplicateEmailException;
import com.celebconfirm.celebrityservice.exceptions.InvalidBookingTransitionException;
import com.celebconfirm.celebrityservice.exceptions.InvalidRequestException;
import com.celebconfirm.celebrityservice.exceptions.MarketingCompanyNotFoundException;
import com.celebconfirm.celebrityservice.exceptions.ProfileHasBookingsException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.RestClientException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.Instant;

@Slf4j
@RestControllerAdvice
public class RestControllerAdvisor {

    @ExceptionHandler({CelebrityNotFoundException.class, CategoryNotFoundException.class,
            MarketingCompanyNotFoundException.class, BookingNotFoundException.class})
    public ResponseEntity<ErrorResponseDto> handleNotFound(RuntimeException e, HttpServletRequest request) {
        return build(HttpStatus.NOT_FOUND, e.getMessage(), request);
    }

    @ExceptionHandler({CategoryInUseException.class, InvalidBookingTransitionException.class,
            ProfileHasBookingsException.class})
    public ResponseEntity<ErrorResponseDto> handleConflict(RuntimeException e, HttpServletRequest request) {
        return build(HttpStatus.CONFLICT, e.getMessage(), request);
    }

    @ExceptionHandler({InvalidRequestException.class, DuplicateEmailException.class,
            MethodArgumentTypeMismatchException.class})
    public ResponseEntity<ErrorResponseDto> handleBadRequest(Exception e, HttpServletRequest request) {
        String message = e instanceof MethodArgumentTypeMismatchException ? "Invalid value in request" : e.getMessage();
        return build(HttpStatus.BAD_REQUEST, message, request);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponseDto> handleDataIntegrity(DataIntegrityViolationException e,
                                                                HttpServletRequest request) {
        log.warn("Data integrity violation", e);
        return build(HttpStatus.CONFLICT, "Request conflicts with existing data", request);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponseDto> handleUnreadableBody(HttpServletRequest request) {
        return build(HttpStatus.BAD_REQUEST, "Malformed request body", request);
    }

    @ExceptionHandler(RestClientException.class)
    public ResponseEntity<ErrorResponseDto> handleUpstreamFailure(RestClientException e, HttpServletRequest request) {
        log.error("Celebrity source call failed", e);
        return build(HttpStatus.BAD_GATEWAY, "Celebrity source unavailable", request);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleAny(Exception e, HttpServletRequest request) {
        if (e instanceof ErrorResponse errorResponse) {
            HttpStatus status = HttpStatus.valueOf(errorResponse.getStatusCode().value());
            return build(status, errorResponse.getBody().getDetail(), request);
        }
        log.error("Unhandled exception", e);
        return build(HttpStatus.INTERNAL_SERVER_ERROR, "Unexpected error", request);
    }

    private ResponseEntity<ErrorResponseDto> build(HttpStatus status, String message, HttpServletRequest request) {
        ErrorResponseDto body = new ErrorResponseDto(Instant.now(), status.value(), status.getReasonPhrase(),
                message, request.getRequestURI());
        return ResponseEntity.status(status).body(body);
    }
}
