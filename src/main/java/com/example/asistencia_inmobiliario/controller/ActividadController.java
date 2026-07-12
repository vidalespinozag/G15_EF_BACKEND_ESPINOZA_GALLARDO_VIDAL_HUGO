package com.example.asistencia_inmobiliario.controller;

import com.example.asistencia_inmobiliario.dto.ActividadResponse;
import com.example.asistencia_inmobiliario.dto.RegistrarActividadRequest;
import com.example.asistencia_inmobiliario.entity.Actividad;
import com.example.asistencia_inmobiliario.service.ActividadService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/actividades")
@RequiredArgsConstructor
public class ActividadController {

    private final ActividadService service;

    @PostMapping
    public ActividadResponse registrar(
            @RequestBody RegistrarActividadRequest request) {

        return service.registrar(request);
    }

    @GetMapping("/mis-actividades")
    public List<Actividad> misActividades() {

        return service.misActividades();
    }
}