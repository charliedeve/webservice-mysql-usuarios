package com.prueba.pruebaUsuarios.auth;

import com.prueba.pruebaUsuarios.jwt.JwtService;
import com.prueba.pruebaUsuarios.model.Usuario;
import com.prueba.pruebaUsuarios.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private JwtService jwtService;

    public String login(String email, String password) {
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (!usuario.getPassword().equals(password)) {
            throw new RuntimeException("Credenciales incorrectas");
        }

        return jwtService.generarToken(usuario.getEmail());
    }
}
