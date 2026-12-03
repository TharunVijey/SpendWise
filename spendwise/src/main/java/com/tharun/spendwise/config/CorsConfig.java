
package com.tharun.spendwise.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
public class CorsConfig {

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration configuration = new CorsConfiguration();

        // Allow the local React frontend.
        configuration.setAllowedOrigins(
                List.of("http://localhost:5173", "https://spendwise-frontend-5f6d.onrender.com")
                
        );

        // Allow required HTTP methods.
        configuration.setAllowedMethods(
                List.of("GET", "POST", "PUT", "DELETE", "OPTIONS")
        );

        // Allow required request headers.
        configuration.setAllowedHeaders(
                List.of("Authorization", "Content-Type")
        );

        // Expose headers if needed by the frontend.
        configuration.setExposedHeaders(
                List.of("Authorization")
        );

        // JWT is sent through Authorization headers, not cookies.
        configuration.setAllowCredentials(false);

        configuration.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration("/**", configuration);

        return source;
    }
}
