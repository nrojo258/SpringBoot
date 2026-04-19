package prat.dam.prat.dam.C2526._6.acd.p04.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import prat.dam.prat.dam.C2526._6.acd.p04.web.model.VisitaMedica;
import prat.dam.prat.dam.C2526._6.acd.p04.web.model.VisitaService;

@Controller
@RequestMapping("/visites")
public class VisitaController {

    @Autowired
    private VisitaService service;

    @GetMapping({"/", ""})
    public String index() {
        return "index";
    }

    @GetMapping("/llista")
    public String llista(Model model) {
        model.addAttribute("visites", service.findAll());
        return "llista";
    }

    @GetMapping("/nova")
    public String nova(Model model) {
        model.addAttribute("visita", new VisitaMedica());
        return "form";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("visita", service.findById(id));
        return "form";
    }

    @GetMapping("/veure/{id}")
    public String veure(@PathVariable Long id, Model model) {
        model.addAttribute("visita", service.findById(id));
        return "view";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute VisitaMedica visita) {
        service.save(visita);
        return "redirect:/visites/llista";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/visites/llista";
    }
}