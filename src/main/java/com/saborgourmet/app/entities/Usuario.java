package com.saborgourmet.app.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "usuarios")
@Data // Genera getters, setters, toString, etc.
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, length = 60)
    private String nombreUsuario; // El username para el login

    @Column(length = 60) // BCrypt genera hashes largos
    private String contrasena; // La contraseña encriptada

    private Boolean estado; // Para habilitar o deshabilitar usuarios

    /*
     * RELACIÓN: Un Usuario tiene MUCHOS Roles
     * FetchType.EAGER: Carga los roles inmediatamente al cargar el usuario.
     * CascadeType.ALL: Si guardo/elimino un usuario, también afecta a sus roles.
     */
    // LÍNEA NUEVA
    @ManyToMany(fetch = FetchType.EAGER, cascade = {CascadeType.MERGE, CascadeType.REFRESH})
    @JoinTable(
            name = "usuarios_roles", // Nombre de la tabla intermedia
            joinColumns = @JoinColumn(name = "usuario_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "rol_id", referencedColumnName = "id")
    )
    private List<Rol> roles;
}