package com.saborgourmet.app.services;

import com.saborgourmet.app.entities.Rol;
import com.saborgourmet.app.entities.Usuario;
import com.saborgourmet.app.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class JpaUserDetailsService implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    @Transactional(readOnly = true) // Usamos 'readOnly' porque esto es solo una consulta
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Optional<Usuario> usuarioOptional = usuarioRepository.findByNombreUsuario(username);

        if (usuarioOptional.isEmpty()) {
            throw new UsernameNotFoundException("Error en el login: no existe el usuario '" + username + "'");
        }

        Usuario usuario = usuarioOptional.get();

        List<GrantedAuthority> authorities = usuario.getRoles()
                .stream()
                .map(rol -> new SimpleGrantedAuthority(rol.getNombre()))
                .collect(Collectors.toList());


        return new User(
                usuario.getNombreUsuario(),
                usuario.getContrasena(),
                usuario.getEstado(),
                true,
                true,
                true,
                authorities
        );
    }
}