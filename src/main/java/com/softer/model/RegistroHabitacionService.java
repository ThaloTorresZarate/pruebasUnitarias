package com.softer.model;

import java.time.LocalDate;

public class RegistroHabitacionService {
    static final String MSG_REQUERIDOS = "Debe ingresar los datos requeridos";
    static final String MSG_HABITACION = "Ingrese una habitación válida";
    static final String MSG_CLIENTE = "Recuerde que el nombre del cliente debe "
            + "contener al menos cuatro caracteres";
    static final String MSG_FECHA = "Debe ingresar una fecha valida";
    static final String MSG_EXITO = "El registro ha sido exitoso";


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
        long letras = cliente.chars().filter(Character::isLetter).count();
        if (letras < 4) {
            return MSG_CLIENTE;
        }
        if (!fechaReserva.isAfter(proveedorFecha.hoy())) {
            return MSG_FECHA;
        }

        repositorio.guardar(new Reserva(habitacion, cliente, fechaReserva));
        return MSG_EXITO;

    }
    private boolean estaVacio(String valor) {
        return valor == null || valor.isBlank();
    }

}
