package service;

import model.Celda;
import model.EntradaSalida;
import model.Usuario;
import model.Vehiculo;

public class EntradaSalidaService {

    public EntradaSalida registrarEntrada(Vehiculo v, Celda c, Usuario u) {
        System.out.println("=== ENTRADA REGISTRADA ===");
        System.out.println("Vehículo: " + v.getPlaca());
        System.out.println("Celda asignada: " + c.getNumero());
        System.out.println("Registrado por: " + u.getNombre());
        EntradaSalida movimiento = new EntradaSalida(v, c, u);
        System.out.println("Fecha entrada: " + movimiento.getFechaEntrada());
        System.out.println();
        return movimiento;
    }

    public void registrarSalida(Vehiculo v, Celda c, Usuario u) {
        System.out.println("=== SALIDA REGISTRADA ===");
        EntradaSalida movimiento = new EntradaSalida(v, c, u);
        movimiento.registrarSalida();
        System.out.println("Vehículo: " + v.getPlaca());
        System.out.println("Fecha salida: " + movimiento.getFechaSalida());
        System.out.println("Registrado por: " + u.getNombre());
    }
}
