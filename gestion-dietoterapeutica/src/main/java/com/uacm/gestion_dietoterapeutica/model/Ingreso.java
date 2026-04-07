package com.uacm.gestion_dietoterapeutica.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Table(name = "ingresos")
@Data
@NoArgsConstructor
public class Ingreso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idIngreso;

    private String piso;
    private String cama;

    @Enumerated(EnumType.STRING)
    private EstatusIngreso estatus;

    @ManyToOne
    @JoinColumn(name = "paciente_id")
    private Paciente paciente;

    @OneToMany(mappedBy = "ingreso", cascade = CascadeType.ALL)
    private List<RestriccionMedica> restricciones;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "detalle_nutricional_id")
    private DetalleNutricional detalleNutricional;

    // AGREGAR ESTA RELACIÓN:
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "plan_hidratacion_id") // Crea la columna en la tabla ingresos
    private PlanHidratacion planHidratacion;
}