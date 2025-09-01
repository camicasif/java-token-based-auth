package com.bnb.config;


import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;

@OpenAPIDefinition(
        info = @Info(
                title = "APIs de servicios para la pelu",
                version = "v1",
                description = "Esta aplicación provee APIs REST para la aplicación mobil la pelu",
                contact = @Contact(
                        name = "Grupo C",
                        email = "camilavargasf1@gmail.com"
                )
        ),
        servers = {
               @Server(
                url = "http://localhost:8081",
                description = " Servidor de desarrollo"
        )
        }
)
@SecurityScheme(
        name = "bearerToken",
        type = SecuritySchemeType.HTTP,
        in = SecuritySchemeIn.HEADER,
        scheme = "bearer",
        bearerFormat = "jwt"
)
public class OpenApiConfig {
}
