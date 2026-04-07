package com.uacm.gestion_dietoterapeutica.controller;

import com.uacm.gestion_dietoterapeutica.model.Ingrediente;
import com.uacm.gestion_dietoterapeutica.repository.IngredienteRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ingredientes")
public class IngredienteController {

    private final IngredienteRepository ingredienteRepo;

    public IngredienteController(IngredienteRepository ingredienteRepo) {
        this.ingredienteRepo = ingredienteRepo;
    }

    @GetMapping("/lista")
    public String listar(Model model) {
        model.addAttribute("ingredientes", ingredienteRepo.findAll());
        return "lista-ingredientes";
    }

    // SOLO UN MÉTODO PARA EL FORMULARIO
    @GetMapping("/nuevo")
    public String formularioNuevo(Model model) {
        model.addAttribute("ingrediente", new Ingrediente());
        return "registro-ingrediente";
    }
    @GetMapping("/eliminar/{id}")
    public String eliminarIngrediente(@PathVariable("id") Long id) {
        try {
            ingredienteRepo.deleteById(id);
        } catch (Exception e) {
            // Si el ingrediente está en un platillo, fallará por integridad referencial
            return "redirect:/ingredientes/lista?error_vinculado";
        }
        return "redirect:/ingredientes/lista";
    }
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Ingrediente ingrediente) {
        ingredienteRepo.save(ingrediente);
        return "redirect:/ingredientes/lista";
    }
}