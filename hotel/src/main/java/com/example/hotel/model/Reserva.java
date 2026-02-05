package com.example.hotel.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Entity
@Data
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Hospede hospede;

    @ManyToOne
    private Quarto quarto;

    private LocalDate checkIn;
    private LocalDate checkOut;

    private Double valorTotal;

    public void calcularValor() {
        long dias = ChronoUnit.DAYS.between(checkIn, checkOut);
        if (dias < 1) {
            dias = 1;
        }
        this.valorTotal = dias * quarto.getValorDiaria();
    }
}
