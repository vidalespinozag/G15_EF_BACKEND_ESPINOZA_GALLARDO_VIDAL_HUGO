package com.example.asistencia_inmobiliario.repository;

import com.example.asistencia_inmobiliario.entity.Ubicacion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UbicacionRepository
        extends JpaRepository<Ubicacion, Long> {
}