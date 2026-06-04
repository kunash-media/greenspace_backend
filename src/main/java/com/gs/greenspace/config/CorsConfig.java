package com.gs.greenspace.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.List;

@Configuration
public class CorsConfig {

    @Bean
    public CorsFilter corsFilter() {

        CorsConfiguration config = new CorsConfiguration();

        // ---------------------------------------------------------------
        // Allowed Origins
        // Add every origin your frontend runs from.
        // During development this covers Live Server (5501), Vite (5173),
        // plain file open (null), and any localhost port variant.
        // For production replace these with your actual domain(s).
        // ---------------------------------------------------------------
        config.setAllowedOrigins(List.of(
                "http://127.0.0.1:5500",
                "http://127.0.0.1:5501",
                "http://127.0.0.1:5502",
                "http://localhost:5500",
                "http://localhost:5501",
                "http://localhost:5502",
                "http://localhost:3000",
                "http://localhost:4200",
                "http://localhost:8080"
        ));

        // ---------------------------------------------------------------
        // Allowed HTTP Methods
        // Must include OPTIONS so the browser preflight request passes.
        // ---------------------------------------------------------------
        config.setAllowedMethods(List.of(
                "GET",
                "POST",
                "PUT",
                "PATCH",
                "DELETE",
                "OPTIONS"
        ));

        // ---------------------------------------------------------------
        // Allowed Request Headers
        // ---------------------------------------------------------------
        config.setAllowedHeaders(List.of(
                "Origin",
                "Content-Type",
                "Accept",
                "Authorization",
                "X-Requested-With",
                "Access-Control-Request-Method",
                "Access-Control-Request-Headers"
        ));

        // ---------------------------------------------------------------
        // Exposed Response Headers
        // Headers the browser is allowed to read from the response.
        // ---------------------------------------------------------------
        config.setExposedHeaders(List.of(
                "Access-Control-Allow-Origin",
                "Access-Control-Allow-Credentials"
        ));

        // ---------------------------------------------------------------
        // Allow cookies / Authorization headers to be sent cross-origin
        // ---------------------------------------------------------------
        config.setAllowCredentials(true);

        // ---------------------------------------------------------------
        // How long (seconds) the browser can cache the preflight response.
        // 3600 = 1 hour — reduces preflight round-trips.
        // ---------------------------------------------------------------
        config.setMaxAge(3600L);

        // Apply this config to every endpoint in the application
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        return new CorsFilter(source);
    }
}
