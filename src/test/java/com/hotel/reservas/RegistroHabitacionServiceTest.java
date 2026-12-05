package com.hotel.reservas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RegistroHabitacionServiceTest {

    @Mock
    private ReservaRepository reservaRepository;

    @InjectMocks
    private RegistroHabitacionService service;

    private String habitacionValida;
    private String clienteValido;
    private LocalDate fechaFutura;

    @BeforeEach
    void setUp() {
        habitacionValida = "101";
        clienteValido = "Carlos";
        fechaFutura = LocalDate.now().plusDays(2);
    }

    @Test
    void test1_deberiaRegistrarHabitacionCuandoDatosSonValidos() {
        when(reservaRepository.existeHabitacion(habitacionValida)).thenReturn(true);

        String resultado = service.registrarHabitacion(habitacionValida, clienteValido, fechaFutura);

        assertEquals("El registro ha sido exitoso", resultado);
    }

    @Test
    void test2_deberiaRetornarErrorCuandoHayCamposEnBlanco() {
        String resultado = service.registrarHabitacion("", clienteValido, fechaFutura);

        assertEquals("Debe ingresar los datos requeridos", resultado);
    }

    @Test
    void test3_deberiaRetornarErrorCuandoHabitacionEsInvalida() {
        String resultado = service.registrarHabitacion("401", clienteValido, fechaFutura);

        assertEquals("Ingrese una habitación valida", resultado);
    }

    @Test
    void test4_deberiaRetornarErrorCuandoNombreClienteEsCorto() {
        String resultado = service.registrarHabitacion(habitacionValida, "Ana", fechaFutura);

        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", resultado);
    }

    @Test
    void test5_deberiaRetornarErrorCuandoFechaReservaNoEsFutura() {
        LocalDate fechaHoy = LocalDate.now();

        String resultado = service.registrarHabitacion(habitacionValida, clienteValido, fechaHoy);

        assertEquals("Debe ingresar una fecha valida", resultado);
    }
}
