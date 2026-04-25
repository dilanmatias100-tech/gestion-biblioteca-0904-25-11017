package com.dilanmatias.gestion.biblioteca11017.app;

// IMPORTANTE: Nota que ahora termina en .Libro y .Biblioteca
import com.dilanmatias.gestion.biblioteca11017.modelo.Libro;
import com.dilanmatias.gestion.biblioteca11017.servicio.Biblioteca;

public class Main {
    public static void main(String[] args) {
        Biblioteca miBiblioteca = new Biblioteca();

        System.out.println("--- INICIANDO SISTEMA DE BIBLIOTECA ---");

        // Agregar 3 libros válidos
        miBiblioteca.agregarLibro(new Libro("Cien años de soledad", "García Márquez", 1967));
        miBiblioteca.agregarLibro(new Libro("Java Moderno", "Dilan Matias", 2024));
        miBiblioteca.agregarLibro(new Libro("El Quijote", "Cervantes", 1605));

        // Intento de libro inválido
        try {
            System.out.println("\nProbando validación de libro inválido...");
            miBiblioteca.agregarLibro(new Libro("", null, -5));
        } catch (IllegalArgumentException e) {
            System.out.println("Error capturado correctamente: " + e.getMessage());
        }

        // Listar libros e indicar si son antiguos
        System.out.println("\n--- Lista de Libros ---");
        for (Libro l : miBiblioteca.obtenerLibros()) {
            System.out.println("Título: " + l.getTitulo() + " | Antiguo: " + (l.esAntiguo() ? "Sí" : "No"));
        }

        // Buscar libro
        String busqueda = "Java Moderno";
        Libro encontrado = miBiblioteca.buscarPorTitulo(busqueda);
        System.out.println("\nBúsqueda de '" + busqueda + "': " + (encontrado != null ? "Encontrado" : "No encontrado"));
    }
}