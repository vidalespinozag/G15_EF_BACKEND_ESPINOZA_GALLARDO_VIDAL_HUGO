package com.example.asistencia_inmobiliario.controller;

import com.example.asistencia_inmobiliario.dto.LoginRequest;
import com.example.asistencia_inmobiliario.dto.LoginResponse;
import com.example.asistencia_inmobiliario.entity.Usuario;
import com.example.asistencia_inmobiliario.repository.UsuarioRepository;
import com.example.asistencia_inmobiliario.security.JwtService;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UsuarioRepository repository;
    private final BCryptPasswordEncoder encoder;
    private final JwtService jwtService;

    public AuthController(
            UsuarioRepository repository,
            BCryptPasswordEncoder encoder,
            JwtService jwtService) {

        this.repository = repository;
        this.encoder = encoder;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody LoginRequest request) {

        Usuario usuario =
                repository
                        .findByEmail(request.getEmail())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Usuario no encontrado"
                                ));

        boolean valido =
                encoder.matches(
                        request.getPassword(),
                        usuario.getPassword()
                );

        if (!valido) {
            throw new RuntimeException(
                    "Credenciales inválidas"
            );
        }

        String token =
                jwtService.generarToken(
                        usuario.getEmail()
                );

        return new LoginResponse(token);
    }
}