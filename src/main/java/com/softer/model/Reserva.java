package com.softer.model;

import java.time.LocalDate;

public record Reserva(String habitacion, String cliente, LocalDate fechaReserva) {
}
