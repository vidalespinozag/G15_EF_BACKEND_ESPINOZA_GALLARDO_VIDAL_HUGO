package com.example.asistencia_inmobiliario.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AsistenciaResponse {

    private Boolean success;

    private String mensaje;

    private Double distancia;

    private Integer radioPermitido;

    private String ubicacion;
}