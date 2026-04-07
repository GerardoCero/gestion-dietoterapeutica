package com.uacm.gestion_dietoterapeutica.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "planes_hidratacion")
@Data
@NoArgsConstructor
public class PlanHidratacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPlan;

    private String descripcion; // Ej: "2 litros de agua al día"
    private Double mililitros;

    // mappedBy debe decir "planHidratacion" (minúscula la p)
    @OneToOne(mappedBy = "planHidratacion")
    private Ingreso ingreso;
}