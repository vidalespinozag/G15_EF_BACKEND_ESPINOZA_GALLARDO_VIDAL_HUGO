package com.example.asistencia_inmobiliario.service.impl;

import com.example.asistencia_inmobiliario.dto.ActividadResponse;
import com.example.asistencia_inmobiliario.dto.RegistrarActividadRequest;
import com.example.asistencia_inmobiliario.entity.Actividad;
import com.example.asistencia_inmobiliario.entity.Usuario;
import com.example.asistencia_inmobiliario.repository.ActividadRepository;
import com.example.asistencia_inmobiliario.repository.UsuarioRepository;
import com.example.asistencia_inmobiliario.service.ActividadService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ActividadServiceImpl
        implements ActividadService {

    private final ActividadRepository actividadRepository;

    private final UsuarioRepository usuarioRepository;

    @Override
    public ActividadResponse registrar(
            RegistrarActividadRequest request) {

        Authentication auth =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        String email = auth.getName();

        Usuario usuario =
                usuarioRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Usuario no encontrado"
                                ));

        Actividad actividad =
                Actividad.builder()
                        .usuario(usuario)
                        .hora(request.getHora())
                        .fecha(request.getFecha())
                        .descripcion(
                                request.getDescripcion()
                        )
                        .fechaRegistro(
                                LocalDateTime.now()
                        )
                        .fechaActualizacion(
                                LocalDateTime.now()
                        )
                        .estado(true)
                        .build();

        actividadRepository.save(actividad);

        return ActividadResponse
                .builder()
                .success(true)
                .mensaje(
                        "Actividad registrada correctamente"
                )
                .build();
    }
    @Override
    public List<Actividad> misActividades() {

        Authentication auth =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        String email = auth.getName();

        Usuario usuario =
                usuarioRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Usuario no encontrado"
                                ));

        return actividadRepository
                .findByUsuarioOrderByFechaDesc(
                        usuario
                );
    }
}