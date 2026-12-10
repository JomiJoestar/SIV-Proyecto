package com.siv.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

/**
 * Entidad JPA que representa una venta registrada en la tienda.
 * Se mapea a la tabla ventas de la base de datos.
 */
@Entity
@Table(name = "ventas")
public class Venta {

    // Identificador autoincremental de la venta
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // Identificador del cliente al que se le realizo la venta
    @Column(nullable = false)
    private int idCliente;

    // Identificador del producto vendido
    @Column(nullable = false)
    private int idProducto;

    @Column(nullable = false)
    private int cantidad;

    @Column(nullable = false)
    private double total;

    // Fecha en la que se registro la venta
    @Column(nullable = false)
    private LocalDate fechaVenta;

    /**
     * Constructor vacio requerido por JPA.
     */
    public Venta() {
    }

    /**
     * Constructor con parametros.
     */
    public Venta(int idCliente, int idProducto, int cantidad, double total, LocalDate fechaVenta) {
        this.idCliente = idCliente;
        this.idProducto = idProducto;
        this.cantidad = cantidad;
        this.total = total;
        this.fechaVenta = fechaVenta;
    }

    // Metodos getter y setter

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public LocalDate getFechaVenta() {
        return fechaVenta;
    }

    public void setFechaVenta(LocalDate fechaVenta) {
        this.fechaVenta = fechaVenta;
    }
}
