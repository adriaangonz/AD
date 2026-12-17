package com.biblioteca.modelo;

// TODO 1: Importa las anotaciones desde jakarta.persistence.* (NUNCA javax.persistence)
// TODO 2: Marca la clase como @Entity y @Table(name = "libros")
public class Libro {

    // TODO 3: Marca id como clave primaria autogenerada (@Id y @GeneratedValue(strategy = GenerationType.IDENTITY))
    private Long id;

    // TODO 4: @Column(nullable = false, length = 150)
    private String titulo;

    // TODO 5: @Column(length = 100)
    private String autor;

    private int ejemplares;
    private int disponibles;

    // TODO 6: Constructor vacío obligatorio para JPA

    // TODO 7: Constructor (String titulo, String autor, int ejemplares) que ponga disponibles = ejemplares

    public Long getId() {
        return id;
    }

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

    @Override
    public String toString() {
        return "Libro{id=" + id + ", titulo='" + titulo + "', autor='" + autor
                + "', disponibles=" + disponibles + "/" + ejemplares + "}";
    }
}
