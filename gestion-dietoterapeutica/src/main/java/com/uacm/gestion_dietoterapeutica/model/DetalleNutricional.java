package com.uacm.gestion_dietoterapeutica.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "detalles_nutricionales")
@Data
@NoArgsConstructor
public class DetalleNutricional {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDetalle;

    private Double peso;
    private Double talla;
    private Double imc;

    @OneToOne(mappedBy = "detalleNutricional")
    private Ingreso ingreso;
}