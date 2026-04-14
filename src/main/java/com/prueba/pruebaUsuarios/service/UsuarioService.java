package com.prueba.pruebaUsuarios.service;


import com.prueba.pruebaUsuarios.DTO.UsuarioDTO;

import java.util.List;

public interface UsuarioService {

    List<UsuarioDTO> buscarUsuarios();

    UsuarioDTO obtenerUsuarioById(Long id);

    UsuarioDTO crearUsuario(UsuarioDTO usuario);

    UsuarioDTO actualizarUsuario(Long id, UsuarioDTO usuario);

    void eliminarUsuario(Long id);

}
