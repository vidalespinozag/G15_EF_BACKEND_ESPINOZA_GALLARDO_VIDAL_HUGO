package com.example.asistencia_inmobiliario.service.impl;

import com.example.asistencia_inmobiliario.entity.Ubicacion;
import com.example.asistencia_inmobiliario.repository.UbicacionRepository;
import com.example.asistencia_inmobiliario.service.UbicacionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UbicacionServiceImpl
        implements UbicacionService {

    private final UbicacionRepository repository;

    public UbicacionServiceImpl(
            UbicacionRepository repository) {

        this.repository = repository;
    }

    @Override
    public Ubicacion guardar(Ubicacion ubicacion) {

        return repository.save(ubicacion);
    }

    @Override
    public List<Ubicacion> listar() {

        return repository.findAll();
    }
}