package com.example.asistencia_inmobiliario.config;

import com.example.asistencia_inmobiliario.entity.Rol;
import com.example.asistencia_inmobiliario.repository.RolRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer
        implements CommandLineRunner {

    private final RolRepository rolRepository;

    @Override
    public void run(String... args) {

        crearRol("ADMIN");
        crearRol("ASESOR");
        crearRol("SUPERVISOR");
    }

    private void crearRol(String nombreRol) {

        if (rolRepository.findByNombre(nombreRol).isEmpty()) {

            Rol rol = new Rol();
            rol.setNombre(nombreRol);

            rolRepository.save(rol);

            System.out.println(
                    "Rol creado: " + nombreRol
            );
        }
    }
}