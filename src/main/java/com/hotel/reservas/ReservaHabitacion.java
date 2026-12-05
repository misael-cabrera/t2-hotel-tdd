package com.hotel.reservas;

import java.time.LocalDate;

public class ReservaHabitacion {

    private String numeroHabitacion;
    private String nombreCliente;
    private LocalDate fechaReserva;

    public ReservaHabitacion(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        this.numeroHabitacion = numeroHabitacion;
        this.nombreCliente = nombreCliente;
        this.fechaReserva = fechaReserva;
    }

    public String getNumeroHabitacion() {
        return numeroHabitacion;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public LocalDate getFechaReserva() {
        return fechaReserva;
    }
}
