package com.GustavoM.Gamedustry.controller;

import com.GustavoM.Gamedustry.model.Modelo;
import com.GustavoM.Gamedustry.repository.ModeloRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ModeloController {
    private final ModeloRepository repository;

    public ModeloController(ModeloRepository repository){
        this.repository = repository;
    }
    @GetMapping("/")
    public String listar(Model model){
        model.addAttribute("registros",repository.findAll());
        return "index";
    }
    @PostMapping("/cadastrar")
    public String cadastrar(Modelo modelo){
        repository.save(modelo);

        return "redirect:/";
    }
}
