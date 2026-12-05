package com.hotel.reservas;

public interface ReservaRepository {

    ReservaHabitacion guardar(ReservaHabitacion reserva);

    boolean existeHabitacion(String numeroHabitacion);
}
