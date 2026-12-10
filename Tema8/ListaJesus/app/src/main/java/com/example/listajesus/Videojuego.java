package com.example.listavideojuegos;

public class Videojuego {
    private int id;
    private String titulo;
    private String anio;
    private String imagen; // ahora guarda la URL de la imagen

    public Videojuego(int id, String titulo, String anio, String imagen) {
        this.id = id;
        this.titulo = titulo;
        this.anio = anio;
        this.imagen = imagen;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAnio() {
        return anio;
    }

    public String getImagen() {
        return imagen;
    }
}