package com.rosario.contactlist.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    OpenAPI customOpenApi(){
        return new OpenAPI()
                .info(new Info()
                        .title("Contact list")
                        .version("v1")
                        .description("Contact list with Java, Spring, Documentation and Tests")
                        .termsOfService("https://github.com/MatheusdoRosario")
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://github.com/MatheusdoRosario"))
                );
    }
}
