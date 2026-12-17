package com.kata.modelo;

import jakarta.persistence.*;

// TODO 1: Pon @Entity y @Table(name = "juegos")
@Entity
@Table(name = "juegos")
public class Juego {

    // TODO 2: Pon @Id y @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // TODO 3: Pon @Column(nullable = false, length = 100)
    @Column(nullable = false, length = 100)
    private String titulo;

    private double precio;

    // TODO 4: Relación N:1 -> Muchos juegos pertenecen a una categoría.
    // Pon @ManyToOne (y opcionalmente @JoinColumn(name = "categoria_id", nullable = false))
    @ManyToOne
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;

    // TODO 5: Constructor vacío obligatorio para JPA

    public Juego() {
    }

    public Juego(String titulo, double precio, Categoria categoria) {
        this.titulo = titulo;
        this.precio = precio;
        this.categoria = categoria;
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "Juego{id=" + id + ", titulo='" + titulo + "', precio=" + precio
                + ", categoria=" + (categoria != null ? categoria.getNombre() : "null") + "}";
    }
}
