package com.labml.mlplatform.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Config Swagger pour la doc de l'API (accessible sur /swagger-ui.html)
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI mlPlatformOpenAPI() {
        Contact contact = new Contact();
        contact.setName("Master Intelligence Artificielle");
        contact.setEmail("contact@labml.local");

        Info info = new Info();
        info.setTitle("API — Plateforme de gestion de datasets et modèles ML");
        info.setDescription("API REST pour la gestion des datasets, modèles de Machine Learning et expérimentations d'un laboratoire de recherche.");
        info.setVersion("v1.0");
        info.setContact(contact);

        return new OpenAPI().info(info);
    }
}