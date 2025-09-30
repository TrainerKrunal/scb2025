package com.example.scb.chennai.denali.advancedjpa.payload;

import java.time.LocalDateTime;

public class APExceptionPayload {

    private  String message;
    private int statusCode;
    private String httpStatus;
    private boolean success;
    private boolean exception;
    private LocalDateTime timestamp;
    private String path;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public String getHttpStatus() {
        return httpStatus;
    }

    public void setHttpStatus(String httpStatus) {
        this.httpStatus = httpStatus;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public boolean isException() {
        return exception;
    }

    public void setException(boolean exception) {
        this.exception = exception;
    }


    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }


    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public APExceptionPayload(String message, int statusCode,
                               String httpStatus, boolean success, boolean exception,
                               LocalDateTime timestamp, String path) {
        this.message = formatMessage(message);
        this.statusCode = statusCode;
        this.httpStatus = httpStatus;
        this.success = success;
        this.exception = exception;
        this.timestamp = timestamp;
        this.path = path;
    }

    public String formatMessage(String message){
        int indexOfDoubleQuotes=message.indexOf("\"");
        message=message.substring(indexOfDoubleQuotes+1);
        message=message.replace("\"","");
        return message;
    }
}
