package com.SprintForge.task_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI taskServiceOpenAPI() {

        return new OpenAPI()
                .info(
                        new Info()
                                .title("SprintForge Task Service API")
                                .version("1.0")
                                .description(
                                        "Task management APIs for SprintForge"
                                )
                );
    }
}