package com.example.practico2.modelo.modelo;

public class Libro {
    private String titulo;
    private String autor;
    private String fechaPublicacion;
    private int cantidadHojas;
    private String resumen;
    private int imagenResId; // referencia al drawable

    public Libro(String titulo, String autor, String fechaPublicacion,
                 int cantidadHojas, String resumen, int imagenResId) {
        this.titulo = titulo;
        this.autor = autor;
        this.fechaPublicacion = fechaPublicacion;
        this.cantidadHojas = cantidadHojas;
        this.resumen = resumen;
        this.imagenResId = imagenResId;
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getFechaPublicacion() { return fechaPublicacion; }
    public int getCantidadHojas() { return cantidadHojas; }
    public String getResumen() { return resumen; }
    public int getImagenResId() { return imagenResId; }
}