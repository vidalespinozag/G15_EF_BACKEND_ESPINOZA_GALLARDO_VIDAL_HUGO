package com.example.asistencia_inmobiliario.service;
import com.example.asistencia_inmobiliario.dto.AsistenciaResponse;
import com.example.asistencia_inmobiliario.dto.RegistrarAsistenciaRequest;

public interface AsistenciaService {

    AsistenciaResponse registrar(
            RegistrarAsistenciaRequest request
    );
}