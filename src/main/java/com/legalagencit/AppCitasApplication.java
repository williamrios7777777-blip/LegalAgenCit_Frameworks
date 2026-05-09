package com.legalagencit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Clase principal que inicia el motor de Spring Boot y el servidor Tomcat embebido
@SpringBootApplication
public class AppCitasApplication {

    public static void main(String[] args) {
        SpringApplication.run(AppCitasApplication.class, args);
    }
}