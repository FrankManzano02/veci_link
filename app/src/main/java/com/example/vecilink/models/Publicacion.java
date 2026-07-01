package com.example.vecilink.models;

public class Publicacion {

    private String titulo;
    private String descripcion;
    private String usuario;
    private String ubicacion;
    private String imagenUri; // 🔥 NUEVO

    public Publicacion(String titulo,
                       String descripcion,
                       String usuario,
                       String ubicacion,
                       String imagenUri) {

        this.titulo = titulo;
        this.descripcion = descripcion;
        this.usuario = usuario;
        this.ubicacion = ubicacion;
        this.imagenUri = imagenUri;
    }

    public String getTitulo() { return titulo; }
    public String getDescripcion() { return descripcion; }
    public String getUsuario() { return usuario; }
    public String getUbicacion() { return ubicacion; }
    public String getImagenUri() { return imagenUri; }
}