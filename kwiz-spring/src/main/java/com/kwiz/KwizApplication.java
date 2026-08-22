package com.kwiz;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Point d'entrée de l'application KWIZ Spring Boot */
@SpringBootApplication
public class KwizApplication {

    public static void main(String[] args) {
        SpringApplication.run(KwizApplication.class, args);
        System.out.println("✅ KWIZ Backend started on http://localhost:8080");
    }

}
