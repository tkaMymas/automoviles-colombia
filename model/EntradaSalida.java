package model;

import java.time.LocalDateTime;

public class EntradaSalida {

    private Vehiculo vehiculo;
    private Celda celda;
    private Usuario usuario;
    private LocalDateTime fechaEntrada;
    private LocalDateTime fechaSalida;

    public EntradaSalida(Vehiculo vehiculo, Celda celda, Usuario usuario) {
        this.vehiculo = vehiculo;
        this.celda = celda;
        this.usuario = usuario;
        this.fechaEntrada = LocalDateTime.now();
    }

    public void registrarSalida() {
        this.fechaSalida = LocalDateTime.now();
    }

    public LocalDateTime getFechaEntrada() {
        return fechaEntrada;
    }

    public LocalDateTime getFechaSalida() {
        return fechaSalida;
    }
}
