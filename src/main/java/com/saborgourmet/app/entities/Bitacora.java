package com.saborgourmet.app.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "bitacora")
@Data
public class Bitacora {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idBitacora;

    // El @ManyToOne es opcional, pero si lo pones, puedes saber
    // qué usuario hizo la acción. Dejémoslo simple por ahora.
    // @ManyToOne
    // @JoinColumn(name = "id_usuario")
    // private Usuario usuario;

    private String nombreUsuario; // Más simple: solo guardamos el nombre

    private String accion; // Ej: "CREAR_USUARIO", "EDITAR_PLATO"

    private LocalDateTime fechaHora;
}