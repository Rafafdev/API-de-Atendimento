package com.projeto.atendimento_api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("🩺 API de Atendimento - Rafaella")
                        .description("API desenvolvida para gerenciar pacientes, atendimentos e condições (CID-10).")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Rafaella Brunorio")
                                .email("rafaellabrunorio@gmail.com"))
                        .license(new License()
                                .name("Licença Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}
