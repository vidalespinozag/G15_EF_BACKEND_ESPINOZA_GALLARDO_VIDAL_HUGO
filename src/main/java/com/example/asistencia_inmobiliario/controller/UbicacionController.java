package com.example.asistencia_inmobiliario.controller;

import com.example.asistencia_inmobiliario.entity.Ubicacion;
import com.example.asistencia_inmobiliario.service.UbicacionService;

import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/ubicaciones")
public class UbicacionController {

    private final UbicacionService service;

    public UbicacionController(
            UbicacionService service) {

        this.service = service;
    }

    @PostMapping
    public Ubicacion crear(
            @RequestBody Ubicacion ubicacion) {

        return service.guardar(ubicacion);
    }

    @GetMapping
    public List<Ubicacion> listar() {

        return service.listar();
    }
}