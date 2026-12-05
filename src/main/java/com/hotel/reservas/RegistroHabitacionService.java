package com.hotel.reservas;

import java.time.LocalDate;

public class RegistroHabitacionService {

    private final ReservaRepository reservaRepository;

    public RegistroHabitacionService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public String registrarHabitacion(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        return "";
    }
}
