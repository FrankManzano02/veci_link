package com.example.vecilink;

public class Usuario {

    public String nombre;
    public String correo;
    public String telefono;
    public String distrito;

    public Usuario() {
        // Constructor vacío requerido por Firebase
    }

    public Usuario(String nombre, String correo,
                   String telefono, String distrito) {

        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.distrito = distrito;
    }
}