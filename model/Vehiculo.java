package model;

public class Vehiculo {
    private String placa;
    private String tipo;
    private String marca;
    private String modelo;
    private String propietario;

    public Vehiculo(String placa, String tipo, String marca, String modelo, String propietario) {
        this.placa = placa;
        this.tipo = tipo;
        this.marca = marca;
        this.modelo = modelo;
        this.propietario = propietario;
    }

    public String getPlaca() { return placa; }
    public String getPropietario() { return propietario; }
}
