package com.saborgourmet.app.config;

import com.saborgourmet.app.entities.Rol;
import com.saborgourmet.app.entities.Usuario;
import com.saborgourmet.app.repositories.RolRepository;
import com.saborgourmet.app.repositories.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    /*
     * Usamos @Lazy aquí para evitar un problema de "dependencia circular"
     * que a veces ocurre entre la configuración de seguridad y
     * este inicializador de datos.
     */
    @Autowired
    @Lazy
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {

        log.info("Iniciando DataInitializer...");


        List<String> roles = Arrays.asList("ROLE_ADMIN", "ROLE_MOZO", "ROLE_COCINERO", "ROLE_CAJERO");

        for (String nombreRol : roles) {
            if (rolRepository.findByNombre(nombreRol).isEmpty()) {
                Rol rol = new Rol();
                rol.setNombre(nombreRol);
                rolRepository.save(rol);
                log.info("Rol Creado: {}", nombreRol);
            }
        }


        if (usuarioRepository.findByNombreUsuario("admin").isEmpty()) {


            Rol rolAdmin = rolRepository.findByNombre("ROLE_ADMIN")
                    .orElseThrow(() -> new RuntimeException("Error: Rol ROLE_ADMIN no encontrado"));

            Usuario admin = new Usuario();
            admin.setNombreUsuario("admin");
            admin.setContrasena(passwordEncoder.encode("admin123")); // Puedes cambiar "admin123" por la que quieras
            admin.setEstado(true);
            admin.setRoles(Arrays.asList(rolAdmin)); // Asignamos la lista de roles

            usuarioRepository.save(admin);
            log.info("Usuario Administrador Creado: admin / admin123");
        }

        log.info("DataInitializer finalizado.");
    }
}