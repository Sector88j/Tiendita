package com.example.login_proyecto.entity.dto;

import com.example.login_proyecto.validation.IsRequired;
import jakarta.validation.constraints.NotBlank;

public class LoginRequest {
    @NotBlank
    @IsRequired
    private String nombre;

    @NotBlank
    private String password;

    public LoginRequest() {
    }

    public LoginRequest(String nombre, String password) {
        this.nombre = nombre;
        this.password = password;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
