package com.example.jparelation.dto;

import java.time.LocalDateTime;

public class ErrorResponse
{

    String message;
    int status;
    LocalDateTime timeStamp;

    public String getMessage() {
        return message;
    }

    public ErrorResponse(String message, int status, LocalDateTime timeStamp) {
        this.message = message;
        this.status = status;
        this.timeStamp = timeStamp;
    }

    public ErrorResponse() {
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }
}
