package com.example.asistencia_inmobiliario.repository;

import com.example.asistencia_inmobiliario.entity.Actividad;
import com.example.asistencia_inmobiliario.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ActividadRepository
        extends JpaRepository<Actividad, Long> {

    List<Actividad> findByUsuarioOrderByFechaDesc(Usuario usuario);

}