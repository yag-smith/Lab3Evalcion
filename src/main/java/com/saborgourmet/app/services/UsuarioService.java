package com.saborgourmet.app.services;

import com.saborgourmet.app.entities.Usuario;
import com.saborgourmet.app.repositories.RolRepository;
import com.saborgourmet.app.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RolRepository rolRepository; // Lo usaremos en el controlador

    @Autowired
    private PasswordEncoder passwordEncoder; // Inyectamos el encriptador

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Usuario obtenerPorId(Long id) {
        return usuarioRepository.findById(id).orElse(null);
    }

    public Usuario guardar(Usuario usuario) {
        // --- ¡LÓGICA DE SEGURIDAD IMPORTANTE! ---
        // Solo encriptamos la contraseña si es nueva o si ha cambiado.
        // Por simplicidad, asumiremos que si la contraseña no es un hash largo, es nueva.
        if (usuario.getContrasena() != null && !usuario.getContrasena().startsWith("$2a$")) {
            usuario.setContrasena(passwordEncoder.encode(usuario.getContrasena()));
        }
        return usuarioRepository.save(usuario);
    }

    public void eliminar(Long id) {
        usuarioRepository.deleteById(id);
    }
}