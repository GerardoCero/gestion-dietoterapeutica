package com.uacm.gestion_dietoterapeutica.model;

import jakarta.persistence.*;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Table(name = "pacientes")
@Data
@NoArgsConstructor
@XmlRootElement(name = "paciente") // Requerido para la certificación XML
@XmlAccessorType(XmlAccessType.FIELD)
public class Paciente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @XmlElement
    private Long idPaciente;

    @XmlElement
    private String nombrePaciente;

    // XmlTransient evita bucles infinitos en el XML si hay relaciones bidireccionales
    @OneToMany(mappedBy = "paciente", cascade = CascadeType.ALL)
    @XmlTransient
    private List<Prescripcion> historial;

    @OneToMany(mappedBy = "paciente", cascade = CascadeType.ALL)
    @XmlTransient
    private List<Ingreso> ingresos;
}