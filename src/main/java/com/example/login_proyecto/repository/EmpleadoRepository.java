package com.example.login_proyecto.repository;

import com.example.login_proyecto.entity.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
    Optional<Empleado> findByNombre(String nombre);

    boolean existsByNombre(String nombre);
}
