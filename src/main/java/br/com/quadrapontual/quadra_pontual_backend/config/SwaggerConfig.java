package br.com.quadrapontual.quadra_pontual_backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityScheme;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        // 1. Define o nome do esquema de segurança (pode ser qualquer string)
        final String securitySchemeName = "bearerAuth";

        return new OpenAPI()
                // 2. Configura as informações gerais da documentação
                .info(new Info()
                        .title("APIs da aplicação Quadra Pontual")
                        .description("Documentação interativa dos endpoints da aplicação.")
                        .version("v1.0.0")
                        .contact(new Contact()
                                .name("Equipe de Desenvolvimento")
                                .email("mendes.neto102@gmail.com")))
                
                // 3. Adiciona o botão "Authorize" na interface do Swagger
                .components(new Components()
                        .addSecuritySchemes(securitySchemeName, new SecurityScheme()
                                .name(securitySchemeName)
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")
                                .description("Insira o token JWT gerado no endpoint de login.")));
    }
}