package com.uacm.gestion_dietoterapeutica.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime; // Clase de Java para manejar fecha y hora con precisión

@Data
@Entity
@Table(name = "agenda_cirugias")
public class Cirugia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * @ManyToOne: Muchas cirugías pueden pertenecer a un mismo paciente a lo largo del tiempo.
     * JoinColumn: Define el nombre de la columna "llave foránea" en MySQL.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "paciente_id")
    private Paciente paciente;

    private LocalDateTime fechaHoraProgramada; // Para el CU-05 (Programar Cirugía)
    private String tipoIntervencion;

    /* EXPLICACIÓN CLÍNICA: Esta entidad es el disparador del CU-06.
       Al existir una cirugía, la capa de servicio buscará esta fecha para
       cancelar automáticamente las bandejas de comida[cite: 26, 38].
    */
}