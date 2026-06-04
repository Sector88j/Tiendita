package com.example.login_proyecto.entity.dto.empleadodto;

public class EmpleadoCreate {

    private String nombre;
    private String password;
    private String email;
    private String telefono;
    private Boolean gerente;

    private Boolean empleado;

    public EmpleadoCreate() {
    }

    public EmpleadoCreate(String nombre, String password, String email, String telefono, Boolean gerente, Boolean empleado) {
        this.nombre = nombre;
        this.password = password;
        this.email = email;
        this.telefono = telefono;
        this.gerente = gerente;
        this.empleado = empleado;
    }

    // getters / setters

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

    public Boolean getGerente() {
        return gerente;
    }

    public void setGerente(Boolean gerente) {
        this.gerente = gerente;
    }

    public Boolean getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Boolean empleado) {
        this.empleado = empleado;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}
