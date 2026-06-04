package com.example.login_proyecto.entity;

import com.example.login_proyecto.validation.IsRequired;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import jakarta.validation.constraints.Email;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "empleado")
public class Empleado extends Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    @NotBlank
    @Size(min = 4, max = 12)
    @IsRequired(message = "{IsRequired.Empleado.nombre}")
    private String nombre;

    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String telefono;

    //se encarga de la conexion entre tablas
    @JsonIgnoreProperties({"empleado", "handler", "hibernateLazyInitializer"})
    @ManyToMany
    @JoinTable(
            name = "empleado_roles",
            joinColumns = @JoinColumn(name="empleado_id"),
            inverseJoinColumns = @JoinColumn(name="roles_id"),
            uniqueConstraints = {@UniqueConstraint(columnNames = {"empleado_id", "roles_id"})}
    )
    private List<Roles> roles;
    //que existe
    private boolean enabled;//para desabilitar usuarios

    //no es de la tabla sino de la clase
    @Transient
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private boolean admin;//no es un campo

    //no es de la tabla sino de la clase
    //al igual que admin se usara luego
    @Transient
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private boolean gerente;

    @Transient
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private boolean empleado;

    @PrePersist
    public void prePersist(){
        enabled = true;
    }

    public Empleado() {
    }

    public Empleado(String password, String nombre) {
        super(password);
        this.nombre = nombre;
        this.roles = new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Roles> getRoles() {
        return roles;
    }

    public void setRoles(List<Roles> roles) {
        this.roles = roles;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public boolean isAdmin() {
        return admin;
    }

    public void setAdmin(boolean admin) {
        this.admin = admin;
    }

    public boolean isGerente() {
        return gerente;
    }

    public boolean isEmpleado() {
        return empleado;
    }

    public void setEmpleado(boolean empleado) {
        this.empleado = empleado;
    }

    public void setGerente(boolean gerente) {
        this.gerente = gerente;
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

    //no mostrar password
    //muestra todo1 el to string
    @Override
    public String toString() {
        return "Empleado{" +
                "nombre='" + nombre + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Empleado empleado = (Empleado) o;
        return enabled == empleado.enabled && admin == empleado.admin && Objects.equals(id, empleado.id) && Objects.equals(nombre, empleado.nombre) && Objects.equals(roles, empleado.roles);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nombre, roles, enabled, admin);
    }
}
