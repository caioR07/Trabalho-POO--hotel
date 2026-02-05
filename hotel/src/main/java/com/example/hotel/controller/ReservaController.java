package com.example.hotel.controller;

import com.example.hotel.model.Reserva;
import com.example.hotel.repository.HospedeRepository;
import com.example.hotel.repository.QuartoRepository;
import com.example.hotel.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/reservas")
public class ReservaController {

    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private HospedeRepository hospedeRepository;

    @Autowired
    private QuartoRepository quartoRepository;

    // LISTAR RESERVAS
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("reservas", reservaRepository.findAll());
        return "reservas";
    }

    // FORMULÁRIO NOVA RESERVA
    @GetMapping("/nova")
    public String nova(Model model) {
        model.addAttribute("hospedes", hospedeRepository.findAll());
        model.addAttribute("quartos",
                quartoRepository.findByStatus("Disponível"));
        return "reserva-form";
    }


    // SALVAR RESERVA
    @PostMapping("/salvar")
    public String salvar(
            @RequestParam Long hospedeId,
            @RequestParam Long quartoId,
            @RequestParam String checkIn,
            @RequestParam String checkOut
    ) {
        Reserva reserva = new Reserva();

        reserva.setHospede(hospedeRepository.findById(hospedeId).orElseThrow());
        reserva.setQuarto(quartoRepository.findById(quartoId).orElseThrow());
        reserva.setCheckIn(java.time.LocalDate.parse(checkIn));
        reserva.setCheckOut(java.time.LocalDate.parse(checkOut));

        reserva.calcularValor();

        reserva.getQuarto().setStatus("Ocupado");
        quartoRepository.save(reserva.getQuarto());

        reservaRepository.save(reserva);

        return "redirect:/reservas";
    }

    // CANCELAR RESERVA
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        Reserva r = reservaRepository.findById(id).orElseThrow();

        r.getQuarto().setStatus("Disponível");
        quartoRepository.save(r.getQuarto());

        reservaRepository.delete(r);

        return "redirect:/reservas";
    }
}
