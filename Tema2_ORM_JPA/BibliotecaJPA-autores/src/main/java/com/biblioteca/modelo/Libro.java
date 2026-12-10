package com.biblioteca.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Entidad Libro para la Parte 3:
 * - Sustituye String autor por la relación @ManyToMany con Autor (tabla libro_autor).
 * - Incluye también el lado inverso @OneToMany(mappedBy = "libro") hacia Prestamo (Práctica UD2-04).
 */
@Entity
@Table(name = "libros")
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String titulo;

    private int ejemplares;

    private int disponibles;

    // Lado propietario de la relación N:M: define la tabla intermedia libro_autor
    @ManyToMany
    @JoinTable(
            name = "libro_autor",
            joinColumns = @JoinColumn(name = "libro_id"),
            inverseJoinColumns = @JoinColumn(name = "autor_id")
    )
    private Set<Autor> autores = new HashSet<>();

    // Lado inverso de la relación 1:N con Prestamo (Práctica UD2-04)
    @OneToMany(mappedBy = "libro")
    private List<Prestamo> prestamos = new ArrayList<>();

    public Libro() {
    }

    public Libro(String titulo, int ejemplares) {
        this.titulo = titulo;
        this.ejemplares = ejemplares;
        this.disponibles = ejemplares;
    }

    /**
     * Sincroniza ambos lados de la relación @ManyToMany en memoria.
     */
    public void addAutor(Autor a) {
        autores.add(a);             // lado propietario: esto es lo que se guarda en BD
        a.getLibros().add(this);    // lado inverso: mantiene coherencia en memoria
    }

    /**
     * Sincroniza ambos lados de la relación 1:N con Prestamo.
     */
    public void addPrestamo(Prestamo p) {
        prestamos.add(p);           // lado inverso: solo memoria
        p.setLibro(this);           // lado propietario: esto es lo que se guarda en BD
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getEjemplares() {
        return ejemplares;
    }

    public void setEjemplares(int ejemplares) {
        this.ejemplares = ejemplares;
    }

    public int getDisponibles() {
        return disponibles;
    }

    public void setDisponibles(int disponibles) {
        this.disponibles = disponibles;
    }

    public Set<Autor> getAutores() {
        return autores;
    }

    public void setAutores(Set<Autor> autores) {
        this.autores = autores;
    }

    public List<Prestamo> getPrestamos() {
        return prestamos;
    }

    public void setPrestamos(List<Prestamo> prestamos) {
        this.prestamos = prestamos;
    }

    /**
     * No imprime colecciones LAZY (autores, prestamos) para evitar LazyInitializationException
     * y bucles infinitos.
     */
    @Override
    public String toString() {
        return "Libro{id=" + id
                + ", titulo='" + titulo + '\''
                + ", ejemplares=" + ejemplares
                + ", disponibles=" + disponibles + '}';
    }
}
