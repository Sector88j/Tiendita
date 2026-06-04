package com.example.login_proyecto.exceptions;

public class EmpleadoNotFoundException extends RuntimeException{
    public EmpleadoNotFoundException(String messege){
        super(messege);
    }
}
