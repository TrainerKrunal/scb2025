package com.example.scb.chennai.denali.springbootdemo.exceptions;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

@ControllerAdvice
public class APIExceptionHandler {

    @ExceptionHandler(ResponseStatusException.class) // whenever ResponseStatusException is thrown from any controller , run this method
    public ResponseEntity<Object> handleAPIException(ResponseStatusException e, WebRequest request){

        String path = request.getDescription(false).replace("url=","");

        //1 Creating a payload with exception details
        APIExceptionPayload payload = new APIExceptionPayload(e.getMessage(),
                                                              e.getStatusCode().value(),
                                                              String.valueOf(e.getStatusCode()),
                                                        false,
                                               true,
                                              LocalDateTime.now(),path);


        //2. Returning the response entity
        return  new ResponseEntity<Object>(payload,e.getStatusCode());


    }
}
