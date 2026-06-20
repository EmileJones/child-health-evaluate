package personal.sun.project.hospital.webserver.configure;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfiguration {
    private static final String TOKEN_HEADER_SCHEME = "token";

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Child Health Evaluate API")
                        .description("Web 接口文档")
                        .version("v1"))
                .components(new Components()
                        .addSecuritySchemes(TOKEN_HEADER_SCHEME, new SecurityScheme()
                                .type(SecurityScheme.Type.APIKEY)
                                .in(SecurityScheme.In.HEADER)
                                .name(TOKEN_HEADER_SCHEME)))
                .addSecurityItem(new SecurityRequirement().addList(TOKEN_HEADER_SCHEME));
    }
}
