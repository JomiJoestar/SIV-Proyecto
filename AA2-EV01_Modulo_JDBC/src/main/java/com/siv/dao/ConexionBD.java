package com.siv.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase utilitaria encargada de establecer la conexion con la base de datos
 * MySQL mediante JDBC.
 */
public class ConexionBD {

    // Constantes de conexion (mayusculas sostenidas separadas por guion bajo)
    private static final String URL = System.getenv().getOrDefault(
            "SIV_DB_URL", "jdbc:mysql://localhost:3306/bd_inventario?serverTimezone=UTC");
    private static final String USUARIO = System.getenv().getOrDefault("SIV_DB_USUARIO", "root");
    private static final String CONTRASENA = System.getenv().getOrDefault("SIV_DB_CONTRASENA", "");

    /**
     * Obtiene una conexion con la base de datos bd_inventario.
     *
     * @return objeto Connection activo
     * @throws SQLException si ocurre un error al conectar
     */
    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
    }
}
