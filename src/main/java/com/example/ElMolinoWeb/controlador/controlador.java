package com.example.ElMolinoWeb.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class controlador {
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("mensaje", "TE DAMOS LA BIENVENIDA AL PLACER de comer riquis");
        return "index"; // Esto buscará index.html en src/main/resources/templates
    }

    @GetMapping("/experiencias")
    public String experiencias(Model model) {
        return "experiencias";
    }

    @GetMapping("/local")
    public String local(Model model) {
        return "local";
    }

    @GetMapping("/regala/tortas")
    public String tortas(Model model) {
        return "regala/tortas";
    }

    @GetMapping("/nuestraHistoria")
    public String nuestraHistoria(Model model) {
        return "nuestraHistoria";
    }
}