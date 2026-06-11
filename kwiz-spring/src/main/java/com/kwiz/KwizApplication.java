package com.kwiz;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * TODO 1.1: Main entry point for KWIZ Spring Boot application
 * 
 * Ce qu'on va apprendre:
 * - Configuration Spring Boot automatique
 * - Dépendances principales (Web, WebSocket, JPA)
 * - Comment démarrer l'appli: mvn spring-boot:run
 */
@SpringBootApplication
public class KwizApplication {

    public static void main(String[] args) {
        SpringApplication.run(KwizApplication.class, args);
        System.out.println("✅ KWIZ Backend started on http://localhost:8080");
    }

}
