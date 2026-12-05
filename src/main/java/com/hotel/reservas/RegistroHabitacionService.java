package com.hotel.reservas;

import java.time.LocalDate;

public class RegistroHabitacionService {

    private final ReservaRepository reservaRepository;

    public RegistroHabitacionService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public String registrarHabitacion(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        if (numeroHabitacion == null || numeroHabitacion.isBlank()
                || nombreCliente == null || nombreCliente.isBlank()
                || fechaReserva == null) {
            return "Debe ingresar los datos requeridos";
        }

        if (!numeroHabitacion.matches("[1-3][0-9]{2}")) {
            return "Ingrese una habitación valida";
        }

        if (nombreCliente.trim().length() < 4) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }

        if (!fechaReserva.isAfter(LocalDate.now())) {
            return "Debe ingresar una fecha valida";
        }

        if (reservaRepository.existeHabitacion(numeroHabitacion)) {
            ReservaHabitacion reserva = new ReservaHabitacion(numeroHabitacion, nombreCliente, fechaReserva);
            reservaRepository.guardar(reserva);
            return "El registro ha sido exitoso";
        }
        return "";
    }
}
