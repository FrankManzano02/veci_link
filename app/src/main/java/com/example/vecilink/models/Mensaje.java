package com.example.vecilink.models;


public class Mensaje {


    private String texto;
    private String emisor;
    private long fecha;


    public Mensaje(){

    }


    public Mensaje(
            String texto,
            String emisor,
            long fecha
    ){

        this.texto = texto;
        this.emisor = emisor;
        this.fecha = fecha;

    }



    public String getTexto() {
        return texto;
    }


    public String getEmisor() {
        return emisor;
    }


    public long getFecha() {
        return fecha;
    }


}