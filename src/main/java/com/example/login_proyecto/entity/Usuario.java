package com.example.login_proyecto.entity;

import com.example.login_proyecto.validation.IsRequired;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.MappedSuperclass;
import jakarta.validation.constraints.NotBlank;

/*@Entity
@Inheritance(strategy = InheritanceType.JOINED)*/
@MappedSuperclass
public abstract class Usuario {
    @NotBlank //para que no venga vacio
    //Permitir que el password llegue en un POST.
    //
    @IsRequired(message = "{IsRequired.Usuario.Password}")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    public Usuario() {
    }

    public Usuario(String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
