package com.example.asistencia_inmobiliario.security;

import com.example.asistencia_inmobiliario.entity.Usuario;
import com.example.asistencia_inmobiliario.repository.UsuarioRepository;

import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomUserDetailsService
        implements UserDetailsService {

    private final UsuarioRepository repository;

    public CustomUserDetailsService(
            UsuarioRepository repository) {

        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(
            String email)
            throws UsernameNotFoundException {

        Usuario usuario = repository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Usuario no encontrado"));

        if (usuario == null) {

            throw new UsernameNotFoundException(
                    "Usuario no encontrado"
            );
        }

        return new User(
                usuario.getEmail(),
                usuario.getPassword(),
                List.of()
        );
    }
}