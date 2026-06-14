package com.example.asistencia_inmobiliario.service.impl;
import com.example.asistencia_inmobiliario.dto.AsistenciaResponse;
import com.example.asistencia_inmobiliario.dto.RegistrarAsistenciaRequest;
import com.example.asistencia_inmobiliario.entity.Asistencia;
import com.example.asistencia_inmobiliario.entity.Ubicacion;
import com.example.asistencia_inmobiliario.entity.Usuario;
import com.example.asistencia_inmobiliario.entity.enums.TipoAsistencia;
import com.example.asistencia_inmobiliario.repository.AsistenciaRepository;
import com.example.asistencia_inmobiliario.repository.UbicacionRepository;
import com.example.asistencia_inmobiliario.repository.UsuarioRepository;
import com.example.asistencia_inmobiliario.service.AsistenciaService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AsistenciaServiceImpl
        implements AsistenciaService {

    private final AsistenciaRepository asistenciaRepository;

    private final UsuarioRepository usuarioRepository;

    private final UbicacionRepository ubicacionRepository;

    @Override
    public AsistenciaResponse registrar(
            RegistrarAsistenciaRequest request) {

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

        double latUsuario =
                request.getLatitud().doubleValue();

        double lngUsuario =
                request.getLongitud().doubleValue();

        List<Ubicacion> ubicaciones =
                ubicacionRepository.findAll();

        boolean dentroDeRango = false;

        double distanciaEncontrada = 0.0;

        String nombreUbicacion = "";

        Integer radioPermitido = 0;

        for (Ubicacion ubicacion : ubicaciones) {

            double distancia =
                    calcularDistancia(
                            latUsuario,
                            lngUsuario,
                            ubicacion.getLat().doubleValue(),
                            ubicacion.getLng().doubleValue()
                    );

            if (distancia <= ubicacion.getRadio()) {

                dentroDeRango = true;

                distanciaEncontrada = distancia;

                nombreUbicacion = ubicacion.getNombre();

                radioPermitido = ubicacion.getRadio();

                break;
            }

            if (nombreUbicacion.isEmpty()) {

                distanciaEncontrada = distancia;

                nombreUbicacion = ubicacion.getNombre();

                radioPermitido = ubicacion.getRadio();
            }
        }

        if (!dentroDeRango) {

            return AsistenciaResponse
                    .builder()
                    .success(false)
                    .mensaje("Fuera de rango permitido")
                    .distancia(
                            Math.round(
                                    distanciaEncontrada * 100.0
                            ) / 100.0
                    )
                    .radioPermitido(radioPermitido)
                    .ubicacion(nombreUbicacion)
                    .build();
        }

        Asistencia asistencia =
                Asistencia.builder()
                        .usuario(usuario)
                        .fecha(LocalDate.now())
                        .hora(LocalTime.now())
                        .tipo(
                                TipoAsistencia.valueOf(
                                        request.getTipo()
                                )
                        )
                        .latitud(request.getLatitud())
                        .longitud(request.getLongitud())
                        .fechaActualizacion(
                                LocalDateTime.now()
                        )
                        .build();

        asistenciaRepository.save(asistencia);

        return AsistenciaResponse
                .builder()
                .success(true)
                .mensaje(
                        "Asistencia registrada correctamente"
                )
                .distancia(
                        Math.round(
                                distanciaEncontrada * 100.0
                        ) / 100.0
                )
                .radioPermitido(radioPermitido)
                .ubicacion(nombreUbicacion)
                .build();
    }

    private double calcularDistancia(
            double lat1,
            double lon1,
            double lat2,
            double lon2) {

        final int R = 6371000;

        double latDistance =
                Math.toRadians(lat2 - lat1);

        double lonDistance =
                Math.toRadians(lon2 - lon1);

        double a =
                Math.sin(latDistance / 2)
                        * Math.sin(latDistance / 2)
                        + Math.cos(Math.toRadians(lat1))
                        * Math.cos(Math.toRadians(lat2))
                        * Math.sin(lonDistance / 2)
                        * Math.sin(lonDistance / 2);

        double c =
                2 * Math.atan2(
                        Math.sqrt(a),
                        Math.sqrt(1 - a)
                );

        return R * c;
    }
}