package com.uacm.gestion_dietoterapeutica.repository;

import com.uacm.gestion_dietoterapeutica.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Long> {
}