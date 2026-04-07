package com.uacm.gestion_dietoterapeutica;

import com.uacm.gestion_dietoterapeutica.model.EstatusIngreso;
import com.uacm.gestion_dietoterapeutica.model.Ingreso;
import com.uacm.gestion_dietoterapeutica.model.Paciente;
import com.uacm.gestion_dietoterapeutica.repository.PacienteRepository;
import com.uacm.gestion_dietoterapeutica.repository.IngresoRepository; // <--- IMPORT CRUCIAL AGREGADO
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GestionDietoterapeuticaApplication {

	public static void main(String[] args) {
		SpringApplication.run(GestionDietoterapeuticaApplication.class, args);
	}

	/**
	 * Bean de prueba para validar la persistencia en MySQL y la relación 5NF.
	 .
	 */
	@Bean
	public CommandLineRunner testDatabase(PacienteRepository pacienteRepo, IngresoRepository ingresoRepo) {
		return args -> {
			System.out.println("\n>>> [SISTEMA UACM] INICIANDO PRUEBA DE PERSISTENCIA...");

			// Validamos si ya existen datos para no duplicar en cada reinicio
			if (pacienteRepo.count() == 0) {
				// 1. Creamos al Paciente (La entidad principal)
				Paciente luisPrueba = new Paciente();
				luisPrueba.setNombrePaciente("Luis Gerardo - Registro Inicial");

				// Guardamos al paciente primero
				pacienteRepo.save(luisPrueba);

				// 2. Creamos su Ingreso hospitalario (La logística del CU-02)
				Ingreso ingresoActual = new Ingreso();
				ingresoActual.setPaciente(luisPrueba); // Vinculamos los objetos
				ingresoActual.setPiso("Piso 1 - Nutrición");
				ingresoActual.setCama("Cama 101");
				ingresoActual.setEstatus(EstatusIngreso.ACTIVO);

				// Guardamos el ingreso (esto crea la llave foránea en MySQL)
				ingresoRepo.save(ingresoActual);

				System.out.println(">>> [SISTEMA UACM] ¡ÉXITO! PACIENTE E INGRESO VINCULADOS CORRECTAMENTE.\n");
			} else {
				System.out.println(">>> [SISTEMA UACM] LA BASE DE DATOS YA CONTIENE REGISTROS. LISTO PARA OPERAR.\n");
			}
		};
	}
}