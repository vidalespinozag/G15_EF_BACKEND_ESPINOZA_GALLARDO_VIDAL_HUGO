package com.example.asistencia_inmobiliario.service;


import com.example.asistencia_inmobiliario.entity.Usuario;

import java.util.List;

public interface UsuarioService {

    Usuario guardar(Usuario usuario);

    List<Usuario> listar();
}