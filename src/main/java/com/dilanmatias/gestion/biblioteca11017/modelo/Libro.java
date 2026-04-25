package com.dilanmatias.gestion.biblioteca11017.modelo;

public class Libro {
    private String titulo;
    private String autor;
    private int yearPublicacion;

    public Libro(String titulo, String autor, int yearPublicacion) {
        if (titulo == null || titulo.isEmpty()) throw new IllegalArgumentException("Título inválido");
        if (autor == null || autor.isEmpty()) throw new IllegalArgumentException("Autor inválido");
        if (yearPublicacion <= 0) throw new IllegalArgumentException("Año debe ser mayor a 0");
        
        this.titulo = titulo;
        this.autor = autor;
        this.yearPublicacion = yearPublicacion;
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getYearPublicacion() { return yearPublicacion; }

    public boolean esAntiguo() {
        return this.yearPublicacion < 2000;
    }
}