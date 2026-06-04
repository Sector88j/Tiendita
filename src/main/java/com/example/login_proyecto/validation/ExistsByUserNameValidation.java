package com.example.login_proyecto.validation;

import com.example.login_proyecto.service.EmpleadoService;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ExistsByUserNameValidation implements ConstraintValidator<IsExistsByUserName, String> {
    @Autowired
    private EmpleadoService service;

    @Override
    public boolean isValid(String nombre, ConstraintValidatorContext context) {
        if (service == null) {
            return true;
        }
        return !service.existsByNombre(nombre);
    }
}
