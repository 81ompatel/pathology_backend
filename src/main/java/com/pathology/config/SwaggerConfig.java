package com.pathology.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI pathologyOpenAPI() {
        return new OpenAPI()
                .info(new Info().title("Pathology Mini Module API")
                        .description("Spring Boot REST API for Pathology Management")
                        .version("v1.0.0"));
    }
}
