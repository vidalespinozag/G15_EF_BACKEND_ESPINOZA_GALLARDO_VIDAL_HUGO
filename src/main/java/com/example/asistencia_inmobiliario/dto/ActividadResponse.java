package com.example.asistencia_inmobiliario.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ActividadResponse {

    private Boolean success;

    private String mensaje;
}