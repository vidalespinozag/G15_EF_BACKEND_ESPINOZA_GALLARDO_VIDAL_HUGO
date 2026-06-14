package com.example.asistencia_inmobiliario.repository;
import com.example.asistencia_inmobiliario.entity.Asistencia;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AsistenciaRepository
        extends JpaRepository<Asistencia, Long> {
}