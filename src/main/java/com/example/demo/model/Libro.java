package com.example.demo.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "libros")
public class Libro{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; //Para asignar un número a cada libro que agreguemos
    // Los datos de mayor importancia para identificar el libro
    private String titulo;
    private String autor;
    private String genero;
    private int diasPrestamo;

    // El Constructor pra registrar el libro
    public Libro(String titulo, String autor, String genero, int diasPrestamo) {
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.diasPrestamo = diasPrestamo;
    }

    public Libro() {
    }

    // métodos y la modificación de la info
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getDiasPrestamo() {
        return diasPrestamo;
    }

    public void setDiasPrestamo(int diasPrestamo) {
        this.diasPrestamo = diasPrestamo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
