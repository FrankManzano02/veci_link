package com.example.vecilink.models;

public class Publicacion {


    private String titulo;
    private String descripcion;
    private String usuario;
    private String uidUsuario;
    private String telefono;
    private String ubicacion;
    private String imagenUri;
    private long fecha;



    // Constructor vacío necesario para Firebase
    public Publicacion() {

    }



    public Publicacion(
            String titulo,
            String descripcion,
            String usuario,
            String telefono,
            String ubicacion,
            String imagenUri,
            String uidUsuario,
            long fecha) {


        this.titulo = titulo;
        this.descripcion = descripcion;
        this.usuario = usuario;
        this.telefono = telefono;
        this.ubicacion = ubicacion;
        this.imagenUri = imagenUri;
        this.uidUsuario = uidUsuario;
        this.fecha = fecha;

    }





    public String getTitulo() {
        return titulo;
    }


    public String getDescripcion() {
        return descripcion;
    }


    public String getUsuario() {
        return usuario;
    }


    public String getUidUsuario() {
        return uidUsuario;
    }


    public String getTelefono() {
        return telefono;
    }


    public String getUbicacion() {
        return ubicacion;
    }


    public String getImagenUri() {
        return imagenUri;
    }


    public long getFecha() {
        return fecha;
    }







    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }


    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }


    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }


    public void setUidUsuario(String uidUsuario) {
        this.uidUsuario = uidUsuario;
    }


    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }


    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }


    public void setImagenUri(String imagenUri) {
        this.imagenUri = imagenUri;
    }


    public void setFecha(long fecha) {
        this.fecha = fecha;
    }

}