package app;

import model.*;
import service.EntradaSalidaService;

public class Main {
    public static void main(String[] args) {

        Vehiculo v = new Vehiculo("ABC123", "Carro", "Chevrolet", "Spark", "Juan Pérez");
        Celda c = new Celda(1, "Disponible");
        Usuario u = new Usuario(1, "Pedro", "Ramírez", "Operador");

        EntradaSalidaService service = new EntradaSalidaService();

        // Registrar entrada
        service.registrarEntrada(v, c, u);

        // Simular salida
        service.registrarSalida(v, c, u);
    }
}
