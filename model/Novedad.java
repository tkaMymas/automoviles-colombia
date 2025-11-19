package model;

import java.time.LocalDateTime;

public class Novedad {
    private String descripcion;
    private LocalDateTime fecha;
    private Vehiculo vehiculo;
    private Usuario usuario;

    public Novedad(String descripcion, Vehiculo vehiculo, Usuario usuario) {
        this.descripcion = descripcion;
        this.vehiculo = vehiculo;
        this.usuario = usuario;
        this.fecha = LocalDateTime.now();
    }
}
