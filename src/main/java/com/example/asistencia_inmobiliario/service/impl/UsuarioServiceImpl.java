package com.example.asistencia_inmobiliario.service.impl;

import com.example.asistencia_inmobiliario.entity.Usuario;
import com.example.asistencia_inmobiliario.repository.UsuarioRepository;
import com.example.asistencia_inmobiliario.service.UsuarioService;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository repository;
    private final BCryptPasswordEncoder encoder;

    public UsuarioServiceImpl(
            UsuarioRepository repository,
            BCryptPasswordEncoder encoder) {

        this.repository = repository;
        this.encoder = encoder;
    }

    @Override
    public Usuario guardar(Usuario usuario) {

        repository.findByEmail(usuario.getEmail())
                .ifPresent(u -> {
                    throw new RuntimeException(
                            "Ya existe un usuario registrado con el correo: "
                                    + usuario.getEmail()
                    );
                });

        usuario.setPassword(
                encoder.encode(usuario.getPassword())
        );

        return repository.save(usuario);
    }

    @Override
    public List<Usuario> listar() {
        return repository.findAll();
    }
}