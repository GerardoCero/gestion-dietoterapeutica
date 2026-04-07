package com.uacm.gestion_dietoterapeutica.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor; // <--- AGREGAR
import lombok.Data;
import lombok.NoArgsConstructor;  // <--- AGREGAR

@Entity
@Table(name = "roles")
@Data
@NoArgsConstructor  // Genera el constructor sin parámetros (requerido por JPA)
@AllArgsConstructor // Genera el constructor con todos los campos (para el DataInitializer)
public class Rol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idRol;

    private String nombre;
}