package com.uacm.gestion_dietoterapeutica.controller;

import com.uacm.gestion_dietoterapeutica.model.Paciente;
import com.uacm.gestion_dietoterapeutica.model.Ingreso;
import com.uacm.gestion_dietoterapeutica.model.RestriccionMedica;
import com.uacm.gestion_dietoterapeutica.repository.PacienteRepository;
import com.uacm.gestion_dietoterapeutica.repository.IngresoRepository;
import com.uacm.gestion_dietoterapeutica.repository.RestriccionMedicaRepository;
import com.uacm.gestion_dietoterapeutica.service.ExportXmlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/pacientes")
public class PacienteController {

    @Autowired
    private PacienteRepository pacienteRepo;

    @Autowired
    private IngresoRepository ingresoRepo;

    @Autowired
    private RestriccionMedicaRepository restriccionRepo;

    @Autowired
    private ExportXmlService xmlService;

    @GetMapping("/lista")
    public String listarPacientes(Model model) {
        model.addAttribute("pacientes", pacienteRepo.findAll());
        return "lista-pacientes";
    }

    @GetMapping("/nuevo")
    public String formularioRegistro(Model model) {
        model.addAttribute("paciente", new Paciente());
        model.addAttribute("ingreso", new Ingreso());
        return "registro-paciente";
    }

    @GetMapping("/editar/{id}")
    public String formularioEditar(@PathVariable Long id, Model model) {
        Paciente paciente = pacienteRepo.findById(id).orElse(null);
        if (paciente == null) return "redirect:/pacientes/lista";

        model.addAttribute("paciente", paciente);

        // Obtenemos el último ingreso registrado para este paciente
        Ingreso ultimoIngreso = paciente.getIngresos().isEmpty() ?
                new Ingreso() :
                paciente.getIngresos().get(paciente.getIngresos().size() - 1);

        model.addAttribute("ingreso", ultimoIngreso);
        return "registro-paciente";
    }

    @Transactional
    @PostMapping("/guardar")
    public String guardarTodo(@ModelAttribute Paciente paciente,
                              @ModelAttribute Ingreso ingreso,
                              @RequestParam(required = false) String alergiaDescripcion) {

        // JPA detecta si el ID existe para decidir entre INSERT o UPDATE
        pacienteRepo.save(paciente);

        ingreso.setPaciente(paciente);
        ingresoRepo.save(ingreso);

        if (alergiaDescripcion != null && !alergiaDescripcion.trim().isEmpty()) {
            RestriccionMedica restriccion = new RestriccionMedica();
            restriccion.setTipoRestriccion("ALERGIA");
            restriccion.setDescripcion(alergiaDescripcion);
            restriccion.setIngreso(ingreso);
            restriccionRepo.save(restriccion);
        }

        return "redirect:/pacientes/lista?exito";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarPaciente(@PathVariable Long id) {
        try {
            // El CascadeType.ALL en el modelo Paciente se encarga de borrar ingresos asociados
            pacienteRepo.deleteById(id);
        } catch (Exception e) {
            return "redirect:/pacientes/lista?error_integridad";
        }
        return "redirect:/pacientes/lista?eliminado";
    }

    @GetMapping(value = "/exportar/{id}", produces = MediaType.APPLICATION_XML_VALUE)
    @ResponseBody
    public ResponseEntity<String> exportarPacienteXml(@PathVariable Long id) {
        Paciente paciente = pacienteRepo.findById(id).orElse(null);
        if (paciente == null) return ResponseEntity.notFound().build();

        String xml = xmlService.generarExpedienteXml(paciente);
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=paciente_" + id + ".xml")
                .body(xml);
    }
}