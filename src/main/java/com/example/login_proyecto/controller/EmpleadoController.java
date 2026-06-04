package com.example.login_proyecto.controller;


import com.example.login_proyecto.entity.Empleado;
import com.example.login_proyecto.entity.dto.empleadodto.EmpleadoCreate;
import com.example.login_proyecto.entity.dto.empleadodto.EmpleadoMapper;
import com.example.login_proyecto.entity.dto.empleadodto.EmpleadoResponse;
import com.example.login_proyecto.service.EmpleadoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

//@CrossOrigin(origins = "http://localhost:4200", originPatterns = "*")
@RestController
@RequestMapping("/auth/empleados")
public class EmpleadoController {

    //servicios
    @Autowired
    private EmpleadoService service;

    //validacion de que es correcto
    private ResponseEntity<?> validation(BindingResult result) {
        Map<String, String> errors = new HashMap<>();

        result.getFieldErrors().forEach(err ->{
            errors.put(err.getField(), "El campo " + err.getField() + " " + err.getDefaultMessage());
        });

        return ResponseEntity.ok().build();//facil para errores
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'GERENTE')")
    @GetMapping
    public List<EmpleadoResponse> list(){
        return service.findAll()
                .stream()
                .map(EmpleadoMapper::toDto)
                .toList();
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'GERENTE')")
    @GetMapping("/{id}")  //
    public ResponseEntity<?> view(@PathVariable Long id) {
        Optional<Empleado> empleado = service.findById(id);
        if (empleado.isPresent()) {
            return ResponseEntity.ok(EmpleadoMapper.toDto(empleado.get()));
        }
        return ResponseEntity.notFound().build();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody EmpleadoCreate dto, BindingResult result){
        if (result.hasErrors()) {
            return validation(result);
        }

        //convierte el dto a entity
        Empleado empleado = new Empleado();
        empleado.setNombre(dto.getNombre());
        empleado.setPassword(dto.getPassword());
        empleado.setGerente(dto.getGerente());
        empleado.setEmail(dto.getEmail());
        empleado.setTelefono(dto.getTelefono());

        Empleado saved = service.save(empleado);

        //conecta el dto con la entity
        return ResponseEntity.status(HttpStatus.CREATED).body(EmpleadoMapper.toDto(saved));
    }

    //elimina
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> delete(@PathVariable Long id){
        Optional<Empleado> empleadoOptional = service.delete(id);
        if (empleadoOptional.isPresent()){
            return ResponseEntity.ok(empleadoOptional.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    //sirve para crear usuarios comunes
    //solo sirve para registro publico aun no se usara
    //@PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody EmpleadoCreate dto, BindingResult result){
        dto.setGerente(false);
        return create(dto, result);
    }

}
