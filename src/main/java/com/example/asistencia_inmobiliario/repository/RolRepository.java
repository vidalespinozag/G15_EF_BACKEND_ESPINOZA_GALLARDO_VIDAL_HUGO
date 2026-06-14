package com.example.asistencia_inmobiliario.repository;

import com.example.asistencia_inmobiliario.entity.Rol;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RolRepository
        extends JpaRepository<Rol, Long> {

    Optional<Rol> findByNombre(String nombre);

}