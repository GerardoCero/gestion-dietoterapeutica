package com.uacm.gestion_dietoterapeutica.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "restricciones_medicas")
@Data
public class RestriccionMedica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idRestriccion;

    private String tipoRestriccion; // Ejemplo: ALERGIA, INTOLERANCIA, DIABETES

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ingreso_id")
    private Ingreso ingreso;
}