package com.softer.model;

import java.time.LocalDate;

public class RegistroHabitacionService {
    static final String MSG_REQUERIDOS = "Debe ingresar los datos requeridos";
    static final String MSG_HABITACION = "Ingrese una habitación válida";
    private final ProveedorFecha proveedorFecha;
    private final ReservaRepositorio repositorio;
    public RegistroHabitacionService(ProveedorFecha proveedorFecha,
                                     ReservaRepositorio repositorio) {
        this.proveedorFecha = proveedorFecha;
        this.repositorio = repositorio;
    }
    public String registrar(String habitacion, String cliente,
                            LocalDate fechaReserva) {
        if (estaVacio(habitacion) || estaVacio(cliente) || fechaReserva == null) {
            return MSG_REQUERIDOS;
        }
        if (!habitacion.matches("[1-3][0-9]{2}")) {
            return MSG_HABITACION;
        }
        return null;
    }
    private boolean estaVacio(String valor) {
        return valor == null || valor.isBlank();
    }

}
