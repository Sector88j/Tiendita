package com.example.login_proyecto.repository;

import com.example.login_proyecto.entity.Roles;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Roles, Long>{
    Optional<Roles> findByName(String name);
}
