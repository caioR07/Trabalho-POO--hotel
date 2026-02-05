package com.example.hotel.controller;

import com.example.hotel.model.Quarto;
import com.example.hotel.repository.QuartoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/quartos")
public class QuartoController {

    @Autowired
    private QuartoRepository quartoRepository;

    @GetMapping
    public String listarQuartos(Model model) {
        model.addAttribute("quartos", quartoRepository.findAll());
        return "quartos";
    }

    @GetMapping("/novo")
    public String novoQuarto(Model model) {
        model.addAttribute("quarto", new Quarto());
        return "quarto-form";
    }

    @PostMapping("/salvar")
    public String salvarQuarto(@ModelAttribute Quarto quarto) {
        quartoRepository.save(quarto);
        return "redirect:/quartos";
    }

    @GetMapping("/editar/{id}")
    public String editarQuarto(@PathVariable Long id, Model model) {
        model.addAttribute("quarto",
                quartoRepository.findById(id).orElseThrow());
        return "quarto-form";
    }

    @GetMapping("/excluir/{id}")
    public String excluirQuarto(@PathVariable Long id) {
        quartoRepository.deleteById(id);
        return "redirect:/quartos";
    }
}
