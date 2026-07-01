package com.example.vecilink.models;

public class Notification {

    private String titulo;
    private String mensaje;

    public Notification(String titulo, String mensaje) {
        this.titulo = titulo;
        this.mensaje = mensaje;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getMensaje() {
        return mensaje;
    }
}