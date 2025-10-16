package com.example.taskmanager.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI expenseTrackerOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Task Manager API")
                        .description("Professional REST API for managing users and tasks. "
                                + "Includes full CRUD operations (Create, Read, Update, Delete) with MySQL database integration. "
                                + "Built using Spring Boot 3 and designed as a clean, extendable base project for freelance and business use cases.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("JAIME SANTA")
                                .email("jsantaflorez.@gmail.com")
                                .url("https://www.siewin.com"))
                );
    }
}

