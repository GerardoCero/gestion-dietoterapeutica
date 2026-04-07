package com.uacm.gestion_dietoterapeutica.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "prescripciones")
@Data
public class Prescripcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // AQUÍ ESTÁ EL ENCHUFE QUE ARREGLA EL ERROR DEL LOG
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "paciente_id")
    private Paciente paciente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ingreso_id")
    private Ingreso ingreso;

    private String tipoDieta;
    private LocalDateTime fechaPrescripcion;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "detalle_nutricional_id")
    private DetalleNutricional detalleNutricional;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "plan_hidratacion_id")
    private PlanHidratacion planHidratacion;
}