package org.spring.reservation.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info().title("Hotel Reservation REST API").version("1.0"));
    }

    @Bean
    public GroupedOpenApi groupedOpenApiPerson() {
        return GroupedOpenApi.builder().group("person")
                .displayName("Person Group")
                .pathsToMatch("/person/**")
                .build();
    }

    @Bean
    public GroupedOpenApi groupedOpenApiHotel() {
        return GroupedOpenApi.builder().group("hotel")
                .displayName("Hotel Group")
                .pathsToMatch("/hotel/**")
                .build();
    }

    @Bean
    public GroupedOpenApi groupedOpenApiOrder() {
        return GroupedOpenApi.builder().group("order")
                .displayName("Order Group")
                .pathsToMatch("/order/**")
                .build();
    }
}
