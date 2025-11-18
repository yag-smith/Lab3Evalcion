package com.saborgourmet.app.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "roles")
@Data // Genera getters, setters, toString, etc. (gracias a Lombok)
public class Rol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // El nombre del rol (Ej: "ROLE_ADMIN", "ROLE_MOZO")
    @Column(unique = true, length = 40)
    private String nombre;
}