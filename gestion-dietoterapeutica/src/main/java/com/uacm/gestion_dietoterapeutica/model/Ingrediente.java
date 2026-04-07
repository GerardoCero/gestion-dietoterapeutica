package com.uacm.gestion_dietoterapeutica.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Table(name = "ingredientes")
@Data
@NoArgsConstructor
public class Ingrediente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ingrediente") // Sincroniza con el log de MySQL
    private Long idIngrediente;

    @Column(nullable = false)
    private String nombre;

    private String unidadMedida;

    @ManyToMany(mappedBy = "ingredientes")
    private List<Platillo> platillos;
}