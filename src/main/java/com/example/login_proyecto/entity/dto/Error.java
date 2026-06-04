package com.example.login_proyecto.entity.dto;

import org.springframework.context.annotation.Bean;

import java.util.Date;

public class Error {
    private Date date;
    private String error;
    private String message;
    private int status;

    public Error() {
    }

    public Error(Date date, String error, String message, int status) {
        this.date = date;
        this.error = error;
        this.message = message;
        this.status = status;
    }

    // Getters and setters

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getMessage() {
        return message;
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
}
