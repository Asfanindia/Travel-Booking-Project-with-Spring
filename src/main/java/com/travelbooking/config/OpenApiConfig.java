
package com.travelbooking.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI travelBookingAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Travel Booking API")
                        .description("REST API Documentation for Travel Booking System")
                        .version("1.0.0"));
    }
}
