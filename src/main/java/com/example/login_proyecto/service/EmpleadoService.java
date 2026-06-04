package com.example.login_proyecto.service;

import com.example.login_proyecto.entity.Empleado;

import java.util.List;
import java.util.Optional;


public interface EmpleadoService {
     Empleado save(Empleado empleado);
     List<Empleado> findAll();
     boolean existsByNombre(String nombre);

     Optional<Empleado> delete(Long id);

     Optional<Empleado> findById(Long id);



}
