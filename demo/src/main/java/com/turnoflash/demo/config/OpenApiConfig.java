package com.turnoflash.demo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI configurarOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("API de Gestión de Turnos - TurnoFlash")
                        .description(
                                "API REST para administrar los turnos del sistema TurnoFlash. " +
                                        "Permite consultar, registrar, actualizar y eliminar turnos."
                        )
                        .version("1.0.0"));
    }
}