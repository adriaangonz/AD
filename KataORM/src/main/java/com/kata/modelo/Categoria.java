package com.kata.modelo;

import jakarta.persistence.*;

// TODO 1: Pon @Entity y @Table(name = "categorias")
@Entity
@Table(name="categorias")
public class Categoria {

    // TODO 2: Pon @Id y @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // TODO 3: Pon @Column(nullable = false, unique = true, length = 50)
    @Column(nullable = false, unique = true, length = 50)
    private String nombre;

    // TODO 4: Constructor vacío obligatorio para JPA

    public Categoria() {
    }

    public Categoria(String nombre) {
        this.nombre = nombre;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Categoria{id=" + id + ", nombre='" + nombre + "'}";
    }
}
