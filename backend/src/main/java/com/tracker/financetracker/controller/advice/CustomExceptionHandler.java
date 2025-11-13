package com.tracker.financetracker.controller.advice;

import com.tracker.financetracker.dto.response.ApiErrorResponse;
import com.tracker.financetracker.exceptions.ApiException;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice(annotations = ControllerAdviceAnnotation.class)
@Log4j2
public class CustomExceptionHandler {
    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ApiErrorResponse> handleGlobalException(ApiException ex) {
        ApiErrorResponse errorResponse = getApiErrorResponseFromApiException(ex);
        log.error("API Exception: {}", ex.getMessage());

        return ResponseEntity.status(ex.getStatusCode())
                .body(errorResponse);
    }

    private ApiErrorResponse getApiErrorResponseFromApiException(ApiException exception) {
        return ApiErrorResponse.builder()
                .exceptionName(exception.getClass().getSimpleName())
                .exceptionMessage(exception.getMessage())
                .code(exception.getStatusCode().toString())
                .build();
    }

}
