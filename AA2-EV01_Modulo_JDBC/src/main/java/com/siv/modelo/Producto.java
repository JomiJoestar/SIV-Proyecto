package com.siv.modelo;

/**
 * Clase modelo que representa un producto del inventario.
 * Sigue el estandar de codificacion definido en la evidencia AA1-EV02.
 */
public class Producto {

    // Atributos de la clase (variables en camelCase)
    private int id;
    private String nombre;
    private String descripcion;
    private double precio;
    private int cantidad;

    /**
     * Constructor vacio requerido para la creacion de objetos.
     */
    public Producto() {
    }

    /**
     * Constructor con parametros para inicializar un producto completo.
     *
     * @param id          identificador del producto
     * @param nombre      nombre del producto
     * @param descripcion descripcion del producto
     * @param precio      precio unitario del producto
     * @param cantidad    cantidad disponible en inventario
     */
    public Producto(int id, String nombre, String descripcion, double precio, int cantidad) {
        this.id = id;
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

    /**
     * Retorna una representacion en texto del producto para mostrarlo por consola.
     */
    @Override
    public String toString() {
        return "ID: " + id
                + " | Nombre: " + nombre
                + " | Descripcion: " + descripcion
                + " | Precio: $" + precio
                + " | Cantidad: " + cantidad;
    }
}
