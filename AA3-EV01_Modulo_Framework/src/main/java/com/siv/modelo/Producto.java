package com.siv.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import org.hibernate.annotations.CreationTimestamp;

/**
 * Entidad JPA que representa la tabla productos de la base de datos.
 * Cada atributo se mapea automaticamente a una columna de la tabla.
 */
@Entity
@Table(name = "productos")
public class Producto {

    // Identificador autoincremental del producto
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 100)
    @NotNull
    @Size(max = 100)
    @Pattern(regexp = "(?s).*[\\p{L}\\p{N}].*")
    private String nombre;

    @Column(length = 255)
    @Size(max = 255)
    private String descripcion;

    @Column(nullable = false)
    @PositiveOrZero
    private double precio;

    @Column(nullable = false)
    @PositiveOrZero
    private int cantidad;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDate fechaRegistro;

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    /**
     * Constructor vacio requerido por JPA.
     */
    public Producto() {
    }

    /**
     * Constructor con parametros para crear un producto.
     */
    public Producto(String nombre, String descripcion, double precio, int cantidad) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    // Metodos getter y setter de cada atributo

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}
