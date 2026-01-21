package com.taller.backend.config;

// --- ¡IMPORTS NUEVOS! ---
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import java.util.Arrays;
// --- FIN IMPORTS NUEVOS ---

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                // --- ¡NUEVO! APLICAMOS LA CONFIGURACIÓN DE CORS ---
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))

                // 2. Deshabilitar CSRF
                .csrf(csrf -> csrf.disable())

                // 3. Configurar las reglas de autorización
                .authorizeHttpRequests(authz -> authz
                        .anyRequest().permitAll()
                );

        return http.build();
    }

    // --- ¡NUEVO BEAN PARA CONFIGURAR CORS GLOBALMENTE! ---
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();

        // 1. Orígenes permitidos (nuestro React app)
        configuration.setAllowedOrigins(Arrays.asList("http://localhost:3000"));

        // 2. Métodos permitidos
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));

        // 3. Encabezados permitidos (todos)
        configuration.setAllowedHeaders(Arrays.asList("*"));

        // 4. Permitir credenciales (si usáramos cookies/sesiones)
        configuration.setAllowCredentials(true);

        // Registramos esta configuración para todas las rutas de nuestra API
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/api/**", configuration); // Solo aplica a /api/

        return source;
    }
}