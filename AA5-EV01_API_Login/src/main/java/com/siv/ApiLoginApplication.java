package com.siv;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la API de registro e inicio de sesion del SIV.
 * Inicia el servidor web embebido y publica los servicios REST.
 */
@SpringBootApplication
public class ApiLoginApplication {

    /**
     * Metodo main que arranca la aplicacion Spring Boot.
     *
     * @param args argumentos de linea de comandos
     */
    public static void main(String[] args) {
        SpringApplication.run(ApiLoginApplication.class, args);
    }
}
