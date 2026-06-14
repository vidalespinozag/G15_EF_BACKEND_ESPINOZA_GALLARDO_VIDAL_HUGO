package com.example.asistencia_inmobiliario.service;

import com.example.asistencia_inmobiliario.dto.ActividadResponse;
import com.example.asistencia_inmobiliario.dto.RegistrarActividadRequest;
import com.example.asistencia_inmobiliario.entity.Actividad;

import java.util.List;

public interface ActividadService {

    ActividadResponse registrar(
            RegistrarActividadRequest request
    );

    List<Actividad> misActividades();
}