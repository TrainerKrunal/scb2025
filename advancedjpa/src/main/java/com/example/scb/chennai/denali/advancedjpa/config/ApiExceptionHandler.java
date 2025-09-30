package com.example.scb.chennai.denali.advancedjpa.config;

import com.example.scb.chennai.denali.advancedjpa.payload.APExceptionPayload;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

@ControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(value = {ResponseStatusException.class})
    public ResponseEntity<APExceptionPayload> handleApiException(
            ResponseStatusException exception, WebRequest request) {

        String path = request.getDescription(false);
        //1. Create the Payload
        APExceptionPayload payload = new APExceptionPayload(
                exception.getMessage(),
                exception.getStatusCode().value(), //404||500
                String.valueOf(exception.getStatusCode()), //404 NOT_FOUND
                false,
                true,
                LocalDateTime.now(),
                path
        );

        //2. Return the response entity
        ResponseEntity<APExceptionPayload> response = new ResponseEntity<>(payload, exception.getStatusCode());

        return response;
    }
}
