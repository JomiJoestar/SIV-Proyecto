package com.siv.dao;

import com.siv.modelo.Producto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase de acceso a datos (DAO) que implementa las operaciones CRUD
 * (insercion, consulta, actualizacion y eliminacion) de la tabla productos.
 */
public class ProductoDAO {

    /**
     * Inserta un nuevo producto en la base de datos.
     *
     * @param producto producto a insertar
     * @return true si la insercion fue exitosa, false en caso contrario
     */
    public boolean insertar(Producto producto) {
        String sql = "INSERT INTO productos (nombre, descripcion, precio, cantidad) VALUES (?, ?, ?, ?)";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setString(1, producto.getNombre());
            consulta.setString(2, producto.getDescripcion());
            consulta.setDouble(3, producto.getPrecio());
            consulta.setInt(4, producto.getCantidad());
            return consulta.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al insertar producto: " + e.getMessage());
            return false;
        }
    }

    /**
     * Consulta todos los productos registrados en la base de datos.
     *
     * @return lista de productos
     */
    public List<Producto> consultarTodos() {
        List<Producto> productos = new ArrayList<>();
        String sql = "SELECT * FROM productos ORDER BY id";

        try (Connection conexion = ConexionBD.obtenerConexion();
             Statement consulta = conexion.createStatement();
             ResultSet resultado = consulta.executeQuery(sql)) {

            while (resultado.next()) {
                productos.add(mapearProducto(resultado));
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar productos: " + e.getMessage());
        }
        return productos;
    }

    /**
     * Consulta un producto por su identificador.
     *
     * @param id identificador del producto
     * @return producto encontrado o null si no existe
     */
    public Producto consultarPorId(int id) {
        String sql = "SELECT * FROM productos WHERE id = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setInt(1, id);
            try (ResultSet resultado = consulta.executeQuery()) {
                if (resultado.next()) {
                    return mapearProducto(resultado);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar producto: " + e.getMessage());
        }
        return null;
    }

    /**
     * Actualiza los datos de un producto existente.
     *
     * @param producto producto con los datos actualizados
     * @return true si la actualizacion fue exitosa, false en caso contrario
     */
    public boolean actualizar(Producto producto) {
        String sql = "UPDATE productos SET nombre = ?, descripcion = ?, precio = ?, cantidad = ? WHERE id = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setString(1, producto.getNombre());
            consulta.setString(2, producto.getDescripcion());
            consulta.setDouble(3, producto.getPrecio());
            consulta.setInt(4, producto.getCantidad());
            consulta.setInt(5, producto.getId());
            return consulta.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar producto: " + e.getMessage());
            return false;
        }
    }

    /**
     * Elimina un producto de la base de datos por su identificador.
     *
     * @param id identificador del producto a eliminar
     * @return true si la eliminacion fue exitosa, false en caso contrario
     */
    public boolean eliminar(int id) {
        String sql = "DELETE FROM productos WHERE id = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setInt(1, id);
            return consulta.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar producto: " + e.getMessage());
            return false;
        }
    }

    /**
     * Convierte un registro del ResultSet en un objeto Producto.
     *
     * @param resultado registro de la consulta
     * @return objeto Producto mapeado
     * @throws SQLException si ocurre un error al leer el registro
     */
    private Producto mapearProducto(ResultSet resultado) throws SQLException {
        Producto producto = new Producto();
        producto.setId(resultado.getInt("id"));
        producto.setNombre(resultado.getString("nombre"));
        producto.setDescripcion(resultado.getString("descripcion"));
        producto.setPrecio(resultado.getDouble("precio"));
        producto.setCantidad(resultado.getInt("cantidad"));
        return producto;
    }
}
