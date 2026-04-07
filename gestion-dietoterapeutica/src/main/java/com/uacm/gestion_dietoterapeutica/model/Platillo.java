package com.uacm.gestion_dietoterapeutica.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Table(name = "platillos")
@Data
@NoArgsConstructor
public class Platillo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPlatillo;

    @Column(nullable = false)
    private String nombrePlatillo;

    private Double caloriasBase;

    // INDICADOR 5: Relación Muchos a Muchos
    @ManyToMany
    @JoinTable(
            name = "platillo_ingredientes",
            joinColumns = @JoinColumn(name = "platillo_id"),
            inverseJoinColumns = @JoinColumn(name = "ingrediente_id")
    )
    private List<Ingrediente> ingredientes;
}