package com.example.asistencia_inmobiliario.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegistrarActividadRequest {

    private Integer hora;

    private LocalDate fecha;

    private String descripcion;
}