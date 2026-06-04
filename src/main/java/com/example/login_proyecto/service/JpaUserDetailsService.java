package com.example.login_proyecto.service;

import com.example.login_proyecto.entity.Empleado;
import com.example.login_proyecto.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class JpaUserDetailsService implements UserDetailsService {

    @Autowired
    private EmpleadoRepository repository;

    @Transactional(readOnly = true)
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<Empleado> userOptional = repository.findByNombre(username);

        if(userOptional.isEmpty()){/*! */
            throw new UsernameNotFoundException(String.format("Username %s no existe en el sistema!", username));// esto = $s es un intercabio
        }

        Empleado empleado = userOptional.orElseThrow();

        List<GrantedAuthority> authorities = empleado.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority(role.getName()))
                .collect(Collectors.toList());

        return new org.springframework.security.core.userdetails.User(empleado.getNombre(),
                empleado.getPassword(),
                empleado.isEnabled(),
                true,
                true,
                true,
                authorities);
    }
}
