package com.infnet.petShop.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI petShopOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Pet Friends API")
                        .description("API de Pedidos com CQRS e Event Sourcing")
                        .version("1.0"));
    }
}
