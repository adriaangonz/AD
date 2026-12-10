package com.biblioteca.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;

/**
 * Entidad Carnet con relación @OneToOne respecto a Socio (Práctica UD2-04).
 * Carnet es el lado propietario porque contiene la clave ajena socio_id (UNIQUE).
 */
@Entity
@Table(name = "carnets")
public class Carnet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 30)
    private String numero;

    @Column(nullable = false)
    private LocalDate caducidad;

    @OneToOne
    @JoinColumn(name = "socio_id", unique = true, nullable = false)
    private Socio socio;

    public Carnet() {
    }

    public Carnet(String numero, LocalDate caducidad, Socio socio) {
        this.numero = numero;
        this.caducidad = caducidad;
        this.socio = socio;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public LocalDate getCaducidad() {
        return caducidad;
    }

    public void setCaducidad(LocalDate caducidad) {
        this.caducidad = caducidad;
    }

    public Socio getSocio() {
        return socio;
    }

    public void setSocio(Socio socio) {
        this.socio = socio;
    }

    @Override
    public String toString() {
        return "Carnet{id=" + id
                + ", numero='" + numero + '\''
                + ", caducidad=" + caducidad
                + ", socio=" + (socio != null ? socio.getNombre() : null) + '}';
    }
}
