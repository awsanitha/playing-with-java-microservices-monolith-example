package com.targa.labs.myboutique.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author Nebrass Lamouchi
 */
@Configuration
public class SwaggerConfiguration {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("MyBoutique API")
                        .version("1.0")
                        .description("Demo project for Playing with Java Microservices on Kubernetes and OpenShift"));
    }
}
