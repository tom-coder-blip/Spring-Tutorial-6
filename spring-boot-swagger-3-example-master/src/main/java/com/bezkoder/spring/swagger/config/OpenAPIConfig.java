package com.bezkoder.spring.swagger.config;

// Import necessary classes for Swagger configuration and Spring annotations
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;

@Configuration // Marks this class as a configuration class for Spring
public class OpenAPIConfig {

    // Injects the development server URL from application.properties
    @Value("http://localhost:8080")
    private String devUrl;

    // Injects the production server URL from application.properties
    @Value("https://bezkoder-api.com")
    private String prodUrl;

    @Bean // Tells Spring to manage this method's return value as a bean
    public OpenAPI myOpenAPI() {
        // Define the development server with its URL and description
        Server devServer = new Server();
        devServer.setUrl(devUrl);
        devServer.setDescription("Server URL in Development environment");

        // Define the production server with its URL and description
        Server prodServer = new Server();
        prodServer.setUrl(prodUrl);
        prodServer.setDescription("Server URL in Production environment");

        // Set contact information for the API
        Contact contact = new Contact();
        contact.setEmail("bezkoder@gmail.com");
        contact.setName("BezKoder");
        contact.setUrl("https://www.bezkoder.com");

        // Define the license type and URL
        License mitLicense = new License().name("MIT License").url("https://choosealicense.com/licenses/mit/");

        // Create the API info section with title, version, contact, description, terms, and license
        Info info = new Info()
                .title("Tutorial Management API")
                .version("1.0")
                .contact(contact)
                .description("This API exposes endpoints to manage tutorials.")
                .termsOfService("https://www.bezkoder.com/terms")
                .license(mitLicense);

        // Return the OpenAPI object with info and server details
        return new OpenAPI().info(info).servers(List.of(devServer, prodServer));
    }
}