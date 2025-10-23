package com.example.moduloAcademicoPI;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
public class ModuloAcademicoPiApplication {

	public static void main(String[] args) {
		SpringApplication.run(ModuloAcademicoPiApplication.class, args);
	}

	@Bean
	public WebMvcConfigurer corsConfigurer() {
		return new WebMvcConfigurer() {
			@Override
			public void addCorsMappings(CorsRegistry registry) {
				registry.addMapping("/**")
						.allowedOrigins("*")    // permite todos los orígenes
						.allowedMethods("*")    // permite todos los métodos (GET, POST, PUT, DELETE, ...)
						.allowedHeaders("*")    // permite todas las cabeceras
						.exposedHeaders("*")    // expone todas las cabeceras al cliente (opcional)
						.allowCredentials(false) // no permitir cookies con "*" en allowedOrigins
						.maxAge(3600);
			}
		};
	}

}
