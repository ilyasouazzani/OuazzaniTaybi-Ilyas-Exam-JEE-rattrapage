package ma.enset.ilyas.ouazzanitaybi.gestioncredits;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(
        title = "API Gestion des Crédits Bancaires",
        version = "1.0",
        description = "Application de gestion de crédits - ENSET 2026 - Ilyas Ouazzani Taybi"
))
@SecurityScheme(
        name = "bearerAuth",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT"
)
public class GestionCreditsApplication {

    public static void main(String[] args) {
        SpringApplication.run(GestionCreditsApplication.class, args);
    }
}
