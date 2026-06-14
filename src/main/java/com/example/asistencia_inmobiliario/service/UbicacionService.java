package com.example.asistencia_inmobiliario.service;

import com.example.asistencia_inmobiliario.entity.Ubicacion;

import java.util.List;

public interface UbicacionService {

    Ubicacion guardar(Ubicacion ubicacion);

    List<Ubicacion> listar();
}