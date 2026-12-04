package com.example.studentmanagement.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI studentOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("Student Management API")
                .description("Microservice de gestion des etudiants - TP6 Spring Boot + Swagger")
                .version("1.0.0")
                .contact(new Contact().name("Mohamed Dani"))
                .license(new License().name("MIT")));
    }
}
