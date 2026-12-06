package com.travelbooking.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.tags.Tag;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.PathItem;
import io.swagger.v3.oas.models.responses.ApiResponse;
import org.springdoc.core.customizers.OpenApiCustomizer;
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
                        .version("1.0.0"))
                .tags(java.util.List.of(
                        new Tag().name("Authentication"),
                        new Tag().name("Places"),
                        new Tag().name("Passengers"),
                        new Tag().name("Reviews"),
                        new Tag().name("Bookings"),
                        new Tag().name("Payments")
                ));
    }

    @Bean
    public OpenApiCustomizer additionalEndpoints() {
        return openApi -> {

            addEndpoint(openApi, "/api/bookings", "post",
                    "Bookings", "Create Booking");
            addEndpoint(openApi, "/api/bookings", "get",
                    "Bookings", "Get All Bookings");
            addEndpoint(openApi, "/api/bookings/{id}", "get",
                    "Bookings", "Get Booking by ID");
            addEndpoint(openApi, "/api/bookings/{id}", "put",
                    "Bookings", "Update Booking");
            addEndpoint(openApi, "/api/bookings/{id}", "delete",
                    "Bookings", "Delete Booking");

            addEndpoint(openApi, "/api/payments", "post",
                    "Payments", "Create Payment");
            addEndpoint(openApi, "/api/payments/{id}", "get",
                    "Payments", "Get Payment by ID");
            addEndpoint(openApi, "/api/payments/{id}/status", "put",
                    "Payments", "Update Payment Status");

            addEndpoint(openApi, "/api/places/{id}/reviews", "get",
                    "Reviews", "Get Reviews by Place ID");
        };
    }

    private void addEndpoint(
            OpenAPI openApi,
            String path,
            String method,
            String tag,
            String summary) {

        if (openApi.getPaths() == null) {
            openApi.setPaths(new io.swagger.v3.oas.models.Paths());
        }

        PathItem pathItem = openApi.getPaths().get(path);

        if (pathItem == null) {
            pathItem = new PathItem();
            openApi.getPaths().addPathItem(path, pathItem);
        }

        Operation operation = new Operation()
                .tags(java.util.List.of(tag))
                .summary(summary)
                .description("Planned endpoint - implementation is not available yet.")
                .responses(new io.swagger.v3.oas.models.responses.ApiResponses()
                        .addApiResponse("200",
                                new ApiResponse().description("Success")));

        switch (method.toLowerCase()) {
            case "get" -> pathItem.setGet(operation);
            case "post" -> pathItem.setPost(operation);
            case "put" -> pathItem.setPut(operation);
            case "delete" -> pathItem.setDelete(operation);
        }
    }
}
