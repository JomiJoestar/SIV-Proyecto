package com.siv;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicacion SIV desarrollada con el framework Spring Boot.
 * Al ejecutarse, inicia el servidor web embebido y publica los servicios REST.
 */
@SpringBootApplication
public class SivApplication {

    /**
     * Metodo main que arranca la aplicacion Spring Boot.
     *
     * @param args argumentos de linea de comandos
     */
    public static void main(String[] args) {
        SpringApplication.run(SivApplication.class, args);
    }
}
