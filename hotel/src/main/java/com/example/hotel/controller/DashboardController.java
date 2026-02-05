package com.example.hotel.controller;

import com.example.hotel.repository.HospedeRepository;
import com.example.hotel.repository.QuartoRepository;
import com.example.hotel.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private QuartoRepository quartoRepository;

    @Autowired
    private HospedeRepository hospedeRepository;

    @Autowired
    private ReservaRepository reservaRepository;

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("totalQuartos", quartoRepository.count());
        model.addAttribute("totalHospedes", hospedeRepository.count());
        model.addAttribute("totalReservas", reservaRepository.count());
        return "dashboard";
    }
}
