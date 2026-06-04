package com.example.login_proyecto.entity.dto.empleadodto;

public class EmpleadoUpdate {

    private String nombre;
    private String password;
    private boolean gerente;
    private String Email;
    private String telefono;

    public EmpleadoUpdate() {
    }

    public EmpleadoUpdate(String nombre, String password, boolean gerente) {
        this.nombre = nombre;
        this.password = password;
        this.gerente = gerente;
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

    public boolean isGerente() {
        return gerente;
    }

    public void setGerente(boolean gerente) {
        this.gerente = gerente;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}
