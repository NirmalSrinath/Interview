package com.ivscheduler;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        // http://localhost:8080/v3/api-docs
        return new OpenAPI()
                .info(new Info()
                    .title("Your API Title")
                    .version("1.0")
                    .description("Documentation for your application's APIs."));
    }
}
