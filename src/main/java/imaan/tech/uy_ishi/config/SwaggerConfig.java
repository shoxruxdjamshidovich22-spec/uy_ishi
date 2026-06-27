package imaan.tech.uy_ishi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI loginApiInfo() {
        return new OpenAPI().info(
                new Info()
                        .title("Login System API")
                        .description("REST API darsi uchun")
                        .version("1.0")
        );
    }
}
