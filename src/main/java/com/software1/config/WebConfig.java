package com.software1.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // Libera todos os endpoints da API (Auth, Usuários, etc.)
                .allowedOrigins("http://localhost:5173") // URL padrão do seu Frontend (Vite)
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // Métodos permitidos
                .allowedHeaders("*") // Permite todos os headers, incluindo o 'Authorization' do JWT
                .allowCredentials(true); // Permite o envio de cookies ou autenticação se necessário
    }
}