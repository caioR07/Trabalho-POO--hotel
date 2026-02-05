package com.example.hotel.controller;

import com.example.hotel.model.Hospede;
import com.example.hotel.repository.HospedeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/hospedes")
public class HospedeController {

    @Autowired
    private HospedeRepository hospedeRepository;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("hospedes", hospedeRepository.findAll());
        return "hospedes";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("hospede", new Hospede());
        return "hospede-form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Hospede hospede) {
        hospedeRepository.save(hospede);
        return "redirect:/hospedes";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("hospede",
                hospedeRepository.findById(id).orElseThrow());
        return "hospede-form";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        hospedeRepository.deleteById(id);
        return "redirect:/hospedes";
    }
}
