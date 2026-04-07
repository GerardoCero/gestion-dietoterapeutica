package com.uacm.gestion_dietoterapeutica.controller;

import com.uacm.gestion_dietoterapeutica.model.Platillo;
import com.uacm.gestion_dietoterapeutica.repository.PlatilloRepository;
import com.uacm.gestion_dietoterapeutica.repository.IngredienteRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/platillos")
public class PlatilloController {

    private final PlatilloRepository platilloRepo;
    private final IngredienteRepository ingredienteRepo;

    public PlatilloController(PlatilloRepository platilloRepo, IngredienteRepository ingredienteRepo) {
        this.platilloRepo = platilloRepo;
        this.ingredienteRepo = ingredienteRepo;
    }

    @GetMapping("/lista")
    public String listar(Model model) {
        model.addAttribute("platillos", platilloRepo.findAll());
        return "lista-platillos";
    }

    @GetMapping("/nuevo")
    public String formulario(Model model) {
        model.addAttribute("platillo", new Platillo());
        // Enviamos todos los ingredientes para el multiselect
        model.addAttribute("todosLosIngredientes", ingredienteRepo.findAll());
        return "registro-platillo";
    }
    @GetMapping("/eliminar/{id}")
    public String eliminarPlatillo(@PathVariable("id") Long id) {
        platilloRepo.deleteById(id);
        return "redirect:/platillos/lista";
    }
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("platillo") Platillo platillo) {
        platilloRepo.save(platillo);
        return "redirect:/platillos/lista";
    }
}