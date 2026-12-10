package com.siv.vista;

import com.siv.dao.ProductoDAO;
import com.siv.modelo.Producto;
import java.util.List;
import java.util.Scanner;

/**
 * Clase principal con menu de consola para probar el CRUD del modulo de
 * productos del Sistema de Inventario y Ventas (SIV).
 * Evidencia GA7-220501096-AA2-EV01.
 */
public class Main {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        ProductoDAO productoDAO = new ProductoDAO();
        int opcion;

        System.out.println("========================================");
        System.out.println("   SISTEMA DE INVENTARIO Y VENTAS (SIV)");
        System.out.println("   Modulo de Productos - JDBC");
        System.out.println("========================================");

        do {
            // Menu principal de opciones
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1. Insertar producto");
            System.out.println("2. Consultar todos los productos");
            System.out.println("3. Consultar producto por ID");
            System.out.println("4. Actualizar producto");
            System.out.println("5. Eliminar producto");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {
                case 1 -> insertarProducto(entrada, productoDAO);
                case 2 -> consultarProductos(productoDAO);
                case 3 -> consultarPorId(entrada, productoDAO);
                case 4 -> actualizarProducto(entrada, productoDAO);
                case 5 -> eliminarProducto(entrada, productoDAO);
                case 6 -> System.out.println("Gracias por usar el sistema. Hasta pronto.");
                default -> System.out.println("Opcion no valida, intente de nuevo.");
            }
        } while (opcion != 6);

        entrada.close();
    }

    /**
     * Captura los datos del producto y los inserta en la base de datos.
     */
    private static void insertarProducto(Scanner entrada, ProductoDAO productoDAO) {
        System.out.print("Nombre: ");
        String nombre = entrada.nextLine();
        System.out.print("Descripcion: ");
        String descripcion = entrada.nextLine();
        System.out.print("Precio: ");
        double precio = entrada.nextDouble();
        System.out.print("Cantidad: ");
        int cantidad = entrada.nextInt();
        entrada.nextLine();

        Producto producto = new Producto(0, nombre, descripcion, precio, cantidad);
        if (productoDAO.insertar(producto)) {
            System.out.println("Producto insertado correctamente.");
        } else {
            System.out.println("No se pudo insertar el producto.");
        }
    }

    /**
     * Muestra todos los productos registrados.
     */
    private static void consultarProductos(ProductoDAO productoDAO) {
        List<Producto> productos = productoDAO.consultarTodos();
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
        } else {
            System.out.println("\n--- LISTADO DE PRODUCTOS ---");
            for (Producto producto : productos) {
                System.out.println(producto);
            }
        }
    }

    /**
     * Consulta un producto por su identificador.
     */
    private static void consultarPorId(Scanner entrada, ProductoDAO productoDAO) {
        System.out.print("ID del producto: ");
        int id = entrada.nextInt();
        entrada.nextLine();

        Producto producto = productoDAO.consultarPorId(id);
        if (producto != null) {
            System.out.println(producto);
        } else {
            System.out.println("Producto no encontrado.");
        }
    }

    /**
     * Actualiza los datos de un producto existente.
     */
    private static void actualizarProducto(Scanner entrada, ProductoDAO productoDAO) {
        System.out.print("ID del producto a actualizar: ");
        int id = entrada.nextInt();
        entrada.nextLine();

        Producto producto = productoDAO.consultarPorId(id);
        if (producto == null) {
            System.out.println("Producto no encontrado.");
            return;
        }

        System.out.print("Nuevo nombre (" + producto.getNombre() + "): ");
        String nombre = entrada.nextLine();
        System.out.print("Nueva descripcion (" + producto.getDescripcion() + "): ");
        String descripcion = entrada.nextLine();
        System.out.print("Nuevo precio (" + producto.getPrecio() + "): ");
        double precio = entrada.nextDouble();
        System.out.print("Nueva cantidad (" + producto.getCantidad() + "): ");
        int cantidad = entrada.nextInt();
        entrada.nextLine();

        producto.setNombre(nombre);
        producto.setDescripcion(descripcion);
        producto.setPrecio(precio);
        producto.setCantidad(cantidad);

        if (productoDAO.actualizar(producto)) {
            System.out.println("Producto actualizado correctamente.");
        } else {
            System.out.println("No se pudo actualizar el producto.");
        }
    }

    /**
     * Elimina un producto por su identificador.
     */
    private static void eliminarProducto(Scanner entrada, ProductoDAO productoDAO) {
        System.out.print("ID del producto a eliminar: ");
        int id = entrada.nextInt();
        entrada.nextLine();

        if (productoDAO.eliminar(id)) {
            System.out.println("Producto eliminado correctamente.");
        } else {
            System.out.println("No se pudo eliminar el producto.");
        }
    }
}
