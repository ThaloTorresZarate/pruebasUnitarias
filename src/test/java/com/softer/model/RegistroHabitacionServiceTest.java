package com.softer.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.ArgumentMatchers.any;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class RegistroHabitacionServiceTest {
    private static final LocalDate HOY = LocalDate.of(2026, 12, 4);
    @Mock
    private ProveedorFecha proveedorFecha;
    @Mock
    private ReservaRepositorio repositorio;
    private RegistroHabitacionService servicio;
    @BeforeEach
    void setUp() {
        servicio = new RegistroHabitacionService(proveedorFecha, repositorio);
    }
    @Test
    @DisplayName("T1: Campo en blanco muestra mensaje de datos requeridos")
    void shouldShowRequiredDataMessageWhenFieldIsBlank() {
        String mensaje = servicio.registrar("", "Maria", HOY.plusDays(1));
        assertEquals("Debe ingresar los datos requeridos", mensaje);
    }

    @Test
    @DisplayName("T2: Habitacion invalida muestra mensaje de habitacion valida")
    void shouldShowInvalidRoomMessageWhenRoomIsInvalid() {
        String mensaje = servicio.registrar("400", "Maria", HOY.plusDays(1));
        assertEquals("Ingrese una habitación válida", mensaje);
        verifyNoInteractions(repositorio);
    }

    @Test
    @DisplayName("T3: Nombre con menos de 4 letras muestra mensaje de nombre")
    void shouldShowInvalidNameMessageWhenNameHasLessThanFourLetters() {
        String mensaje = servicio.registrar("101", "Ana", HOY.plusDays(1));
        assertEquals("Recuerde que el nombre del cliente debe contener "
                + "al menos cuatro caracteres", mensaje);
        verifyNoInteractions(repositorio);
    }

    @Test
    @DisplayName("T4: Fecha no mayor a la actual muestra mensaje de fecha")
    void shouldShowInvalidDateMessageWhenDateIsNotAfterToday() {
        when(proveedorFecha.hoy()).thenReturn(HOY);
        String mensaje = servicio.registrar("101", "Maria", HOY);
        assertEquals("Debe ingresar una fecha valida", mensaje);
        verifyNoInteractions(repositorio);
    }

    @Test
    @DisplayName("T5: Datos validos guardan la reserva y muestran exito")
    void shouldRegisterReservationWhenDataIsValid() {
        when(proveedorFecha.hoy()).thenReturn(HOY);
        String mensaje = servicio.registrar("101", "Maria", HOY.plusDays(1));
        assertEquals("El registro ha sido exitoso", mensaje);
        verify(repositorio).guardar(any(Reserva.class));
    }


}
