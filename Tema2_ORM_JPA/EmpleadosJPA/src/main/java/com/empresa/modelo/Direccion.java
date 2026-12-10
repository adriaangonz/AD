package com.empresa.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

/**
 * Tipo embebible que agrupa los datos de dirección dentro de la tabla del propietario (empleados).
 * No es una entidad: no tiene @Id ni tabla propia.
 */
@Embeddable
public class Direccion {

    @Column(length = 120)
    private String calle;

    @Column(length = 10)
    private String numero;

    @Column(length = 60)
    private String ciudad;

    @Column(name = "codigo_postal", length = 10)
    private String codigoPostal;

    public Direccion() {
    }

    public Direccion(String calle, String numero, String ciudad, String codigoPostal) {
        this.calle = calle;
        this.numero = numero;
        this.ciudad = ciudad;
        this.codigoPostal = codigoPostal;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    @Override
    public String toString() {
        return calle + " " + numero + ", " + codigoPostal + " " + ciudad;
    }
}
