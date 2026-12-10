package com.empresa.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidad Empleado (Práctica UD2-03: Mapeo de entidades y valores).
 * Incluye: @Id IDENTITY, @Column(unique, length, precision/scale),
 * @Enumerated(STRING), @Embedded, método calculado sin columna y callbacks JPA (@PrePersist/@PreUpdate).
 */
@Entity
@Table(name = "empleados")
public class Empleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 9)
    private String dni;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(length = 80)
    private String oficio;

    @Column(precision = 10, scale = 2)
    private BigDecimal salario;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Departamento departamento;

    @Embedded
    private Direccion direccion;

    @Column(updatable = false, nullable = false)
    private LocalDateTime creado;

    @Column(nullable = false)
    private LocalDateTime modificado;

    public Empleado() {
    }

    public Empleado(String dni, String nombre, String oficio, BigDecimal salario,
                    Departamento departamento, Direccion direccion) {
        this.dni = dni;
        this.nombre = nombre;
        this.oficio = oficio;
        this.salario = salario;
        this.departamento = departamento;
        this.direccion = direccion;
    }

    /**
     * Callback estándar de JPA ejecutado automáticamente antes de persist() (INSERT).
     */
    @PrePersist
    protected void alCrear() {
        creado = LocalDateTime.now();
        modificado = creado;
    }

    /**
     * Callback estándar de JPA ejecutado automáticamente antes de actualizar (UPDATE).
     */
    @PreUpdate
    protected void alModificar() {
        modificado = LocalDateTime.now();
    }

    /**
     * Valor calculado en Java (14 pagas). Al usar acceso por atributo, los métodos no generan columna.
     */
    public BigDecimal getSalarioAnual() {
        if (salario == null) {
            return BigDecimal.ZERO;
        }
        return salario.multiply(new BigDecimal("14"));
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getOficio() {
        return oficio;
    }

    public void setOficio(String oficio) {
        this.oficio = oficio;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    public LocalDateTime getCreado() {
        return creado;
    }

    public LocalDateTime getModificado() {
        return modificado;
    }

    @Override
    public String toString() {
        return "Empleado{id=" + id
                + ", dni='" + dni + '\''
                + ", nombre='" + nombre + '\''
                + ", oficio='" + oficio + '\''
                + ", salario=" + salario
                + ", salarioAnual=" + getSalarioAnual()
                + ", departamento=" + departamento
                + ", direccion=" + direccion
                + ", creado=" + creado
                + ", modificado=" + modificado + '}';
    }
}
