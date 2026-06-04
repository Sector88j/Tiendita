package com.example.login_proyecto.service.Impl;

import com.example.login_proyecto.entity.Empleado;
import com.example.login_proyecto.entity.dto.LoginRequest;
import com.example.login_proyecto.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class LoginServiceImpl {
    @Autowired
    private final EmpleadoRepository empleadoRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public LoginServiceImpl(EmpleadoRepository empleadoRepository, PasswordEncoder passwordEncoder) {
        this.empleadoRepository = empleadoRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Empleado login(LoginRequest request) {

        // Buscar usuario por nombre
        Empleado empleado = empleadoRepository.findByNombre(request.getNombre())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Usuario o contraseña incorrectos"));

        // Validar password
        /*if (!request.getPassword().equals(empleado.getPassword())) {
            throw new RuntimeException("Password incorrecto");
        }*/
        if (!passwordEncoder.matches(
                request.getPassword(),
                empleado.getPassword())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Usuario o contraseña incorrectos"
            );

            // aquí podrías generar JWT si quieres
        }
        return empleado;
    }
}