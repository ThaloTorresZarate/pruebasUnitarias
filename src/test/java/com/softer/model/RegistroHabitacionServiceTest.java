package com.softer.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;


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

}
