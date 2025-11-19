package model;

public class Usuario {
    private int id;
    private String nombre;
    private String apellido;
    private String rol;

    public Usuario(int id, String nombre, String apellido, String rol) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.rol = rol;
    }

    public String getNombre() { return nombre; }
}
