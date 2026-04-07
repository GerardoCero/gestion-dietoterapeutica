package com.uacm.gestion_dietoterapeutica.controller;

import com.uacm.gestion_dietoterapeutica.model.AsignacionMenu;
import com.uacm.gestion_dietoterapeutica.repository.AsignacionMenuRepository;
import com.uacm.gestion_dietoterapeutica.repository.IngresoRepository;
import com.uacm.gestion_dietoterapeutica.repository.PlatilloRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/menus")
public class MenuController {

    private final AsignacionMenuRepository menuRepo;
    private final IngresoRepository ingresoRepo;
    private final PlatilloRepository platilloRepo;

    public MenuController(AsignacionMenuRepository menuRepo, IngresoRepository ingresoRepo, PlatilloRepository platilloRepo) {
        this.menuRepo = menuRepo;
        this.ingresoRepo = ingresoRepo;
        this.platilloRepo = platilloRepo;
    }

    @GetMapping("/lista")
    public String listar(Model model) {
        model.addAttribute("asignaciones", menuRepo.findAll());
        return "lista-menus";
    }

    @GetMapping("/nuevo")
    public String formulario(Model model) {
        AsignacionMenu asignacion = new AsignacionMenu();
        asignacion.setFechaHora(LocalDateTime.now());
        asignacion.setEstado("PENDIENTE");

        model.addAttribute("asignacion", asignacion);
        model.addAttribute("todosLosIngresos", ingresoRepo.findAll());
        model.addAttribute("todosLosPlatillos", platilloRepo.findAll());
        return "registro-menu";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("asignacion") AsignacionMenu asignacion) {
        menuRepo.save(asignacion);
        return "redirect:/menus/lista";
    }
}