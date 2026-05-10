package org.cardona.cripto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal que inicializa y ejecuta la aplicación Spring Boot.
 */
@SpringBootApplication
public class CriptoApplication {

    /**
     * Punto de entrada de la aplicación.
     * @param args argumentos de línea de comandos.
     */
    public static void main(String[] args) {
        SpringApplication.run(CriptoApplication.class, args);
    }

}
