package com.sofka.transaction_service.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAPIConfig {

    @Bean
    public OpenAPI openAPITransactionService() {
        return new OpenAPI()
                .info(new Info().title("Transaction Service API")
                        .version("v0.0.1")
                        .description("Documentation about all endpoint to call Transaction Service APIs"));
    }

}
