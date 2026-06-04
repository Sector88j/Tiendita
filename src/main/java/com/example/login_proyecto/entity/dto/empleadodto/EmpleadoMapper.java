package com.example.login_proyecto.entity.dto.empleadodto;

import com.example.login_proyecto.entity.Empleado;

public class EmpleadoMapper {
    public static EmpleadoResponse toDto(Empleado e){
        return new EmpleadoResponse(
                e.getId(),
                e.getNombre(),
                e.getEmail(),
                e.getTelefono()
        );
    }

    public static void patchEntity(Empleado empleado, EmpleadoUpdate dto){
        if(dto.getNombre() != null){
            empleado.setNombre(dto.getNombre());
        }
        if(dto.getPassword() != null){
            empleado.setPassword(dto.getPassword());
        }
        if(dto.isGerente()){
            empleado.setGerente(dto.isGerente());
        }
    }
}
