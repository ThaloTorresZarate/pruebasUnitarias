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
        return null;
    }

}
