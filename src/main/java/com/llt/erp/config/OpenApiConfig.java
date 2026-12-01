package com.llt.erp.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI erpOpenAPI() {
        return new OpenAPI().info(new Info().title("ERP System APIs")
                .description("REST API documentation for Employee and ERP resource management").version("1.0.0")
                .contact(new Contact().name("Mohaned Salaheldin").email("mo24@gmail.com")))
                .servers(List.of(new Server().url("http://localhost:8080").description("Local Development Server")));
    }
}
