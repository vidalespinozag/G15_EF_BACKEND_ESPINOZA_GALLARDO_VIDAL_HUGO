package com.example.asistencia_inmobiliario.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegistrarAsistenciaRequest {

    private String tipo;

    private BigDecimal latitud;

    private BigDecimal longitud;
}