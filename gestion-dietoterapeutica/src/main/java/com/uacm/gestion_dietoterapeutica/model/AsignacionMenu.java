package com.uacm.gestion_dietoterapeutica.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "asignaciones_menus")
@Data
@NoArgsConstructor
public class AsignacionMenu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime fechaHora;
    private String turno; // DESAYUNO, COMIDA, CENA
    private String estado; // PENDIENTE, ENTREGADO

    @ManyToOne
    @JoinColumn(name = "ingreso_id")
    private Ingreso ingreso;

    @ManyToOne
    @JoinColumn(name = "platillo_id")
    private Platillo platillo;
}