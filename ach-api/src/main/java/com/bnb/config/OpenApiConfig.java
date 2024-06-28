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
                title = "APIs de Pago para BNB",
                version = "v1",
                description = "Esta aplicación provee APIs REST para la aplicación web de pagos " +
                        "de BNB",
                contact = @Contact(
                        name = "Ricardo Laredo",
                        email = "ing.rlaredo@gmail.com"
                )
        ),
        servers = {
                @Server(
                        url = "http://172.16.40.118:8081",
                        description = " Servidor de desarrollo"
                ), @Server(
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
