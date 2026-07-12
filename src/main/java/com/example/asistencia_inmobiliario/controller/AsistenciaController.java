package com.example.asistencia_inmobiliario.controller;
import com.example.asistencia_inmobiliario.dto.RegistrarAsistenciaRequest;
import com.example.asistencia_inmobiliario.entity.Asistencia;
import com.example.asistencia_inmobiliario.service.AsistenciaService;

import org.springframework.web.bind.annotation.*;

import com.example.asistencia_inmobiliario.dto.AsistenciaResponse;
import com.example.asistencia_inmobiliario.dto.RegistrarAsistenciaRequest;
import com.example.asistencia_inmobiliario.service.AsistenciaService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/asistencias")
@RequiredArgsConstructor
public class AsistenciaController {

    private final AsistenciaService service;

    @PostMapping
    public AsistenciaResponse registrar(
            @RequestBody RegistrarAsistenciaRequest request) {

        return service.registrar(request);
    }
}