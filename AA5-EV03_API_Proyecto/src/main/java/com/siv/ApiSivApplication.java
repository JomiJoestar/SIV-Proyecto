package com.siv;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la API del proyecto SIV.
 * Publica los servicios web de productos, clientes, ventas y usuarios.
 */
@SpringBootApplication
public class ApiSivApplication {

    /**
     * Metodo main que arranca la aplicacion Spring Boot.
     *
     * @param args argumentos de linea de comandos
     */
    public static void main(String[] args) {
        SpringApplication.run(ApiSivApplication.class, args);
    }
}
