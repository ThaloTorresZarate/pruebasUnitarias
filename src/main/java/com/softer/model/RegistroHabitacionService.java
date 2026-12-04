package com.softer.model;

import java.time.LocalDate;

public class RegistroHabitacionService {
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
            return "Debe ingresar los datos requeridos";
        }
        if (!habitacion.matches("[1-3][0-9]{2}")) {
            return "Ingrese una habitación válida";
        }
        return null;
    }
    private boolean estaVacio(String valor) {
        return valor == null || valor.isBlank();
    }

}
