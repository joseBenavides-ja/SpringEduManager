package com.springedumanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringEduManagerApplication {

    public static void main(String[] args) {
        // Este es el punto de entrada del proyecto.
        // Desde aqui Spring Boot levanta toda la aplicacion web.
        SpringApplication.run(SpringEduManagerApplication.class, args);
    }

}
