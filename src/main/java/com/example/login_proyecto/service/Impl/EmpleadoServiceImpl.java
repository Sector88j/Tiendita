package com.example.login_proyecto.service.Impl;

import com.example.login_proyecto.entity.Empleado;
import com.example.login_proyecto.entity.Roles;
import com.example.login_proyecto.repository.EmpleadoRepository;
import com.example.login_proyecto.repository.RoleRepository;
import com.example.login_proyecto.service.EmpleadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EmpleadoServiceImpl implements EmpleadoService {

    @Autowired
    private final EmpleadoRepository empleadoRepository;

    @Autowired
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public EmpleadoServiceImpl(EmpleadoRepository empleadoRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.empleadoRepository = empleadoRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public Empleado save(/*EmpleadoCreate, */Empleado empleado) {
        List<Roles> roles = new ArrayList<>();

        //para administrador
        if (Boolean.TRUE.equals(empleado.isAdmin())) {
            roles.add(roleRepository.findByName("ROLE_ADMIN")
                    .orElseThrow(() -> new RuntimeException("ROLE_ADMIN no existe")));
        }

        //para gerente lame botas del admin
         if (Boolean.TRUE.equals(empleado.isGerente())) {
            roles.add(roleRepository.findByName("ROLE_GERENTE")
                    .orElseThrow(() -> new RuntimeException("ROLE_GERENTE no existe")));
        }

        //para empleado comun gana pan
        if (Boolean.TRUE.equals(empleado.isEmpleado())){
            roles.add(roleRepository.findByName("ROLE_EMPLEADO")
                    .orElseThrow(() -> new RuntimeException("ROLE_EMPLEADO no existe")));
        }

        empleado.setPassword(
                passwordEncoder.encode(empleado.getPassword())
        );
        empleado.setRoles(roles);
        return empleadoRepository.save(empleado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Empleado> findAll() {
        return (List<Empleado>) empleadoRepository.findAll();
    }

    @Override
    public boolean existsByNombre(String nombre) {
        return empleadoRepository.existsByNombre(nombre);
    }

    @Override
    public Optional<Empleado> delete(Long id) {

        Optional<Empleado> empleadoOptional = empleadoRepository.findById(id);

        if (empleadoOptional.isPresent()) {

            Empleado empleado = empleadoOptional.get();

            boolean isAdmin = empleado.getRoles().stream()
                    .anyMatch(role -> role.getName().equals("ROLE_ADMIN"));

            if (isAdmin) {
                throw new RuntimeException("No puedes eliminar un ADMIN");
            }

            empleadoRepository.deleteById(id);
        }

        return empleadoOptional;
    }

    @Override
    public Optional<Empleado> findById(Long id) {
        return empleadoRepository.findById(id);
    }
}
