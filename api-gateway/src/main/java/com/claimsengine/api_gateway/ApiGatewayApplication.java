package com.claimsengine.api_gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ApiGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiGatewayApplication.class, args);
	}

	// This Bean explicitly hardwires the routing logic into the JVM
	@Bean
	public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
		return builder.routes()
				// Route 1: Any URL starting with /api/v1/auth goes to port 8081
				.route("auth-service", r -> r.path("/api/v1/auth/**")
						.uri("http://localhost:8081"))

				// Route 2: Any URL starting with /api/v1/claims goes to port 8082
				.route("claims-service", r -> r.path("/api/v1/claims/**")
						.uri("http://localhost:8082"))
				.build();
	}
}