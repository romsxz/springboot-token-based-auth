package com.auth.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Spring Boot Token-Based Authentication API",
                version = "1.0.0",
                description = """
                        A production-ready JWT authentication API with Role-Based Access Control (RBAC).
                        
                        ## How to Authenticate
                        1. **Register** a new user via `POST /api/v1/auth/register`
                        2. **Login** via `POST /api/v1/auth/login` to receive an `access_token`
                        3. Click the **Authorize** button (🔒) at the top right
                        4. Enter: `Bearer <your_access_token>`
                        5. All protected endpoints will now be accessible
                        
                        ## Default Users (seeded on startup)
                        | Email | Password | Role |
                        |-------|----------|------|
                        | admin@example.com | Admin@1234 | ADMIN |
                        | manager@example.com | Manager@1234 | MANAGER |
                        | user@example.com | User@1234 | USER |
                        
                        ## Roles & Permissions
                        - **ADMIN** – Full access to all endpoints
                        - **MANAGER** – Access to manager and user endpoints
                        - **USER** – Access to own profile only
                        """,
                contact = @Contact(
                        name = "API Support",
                        email = "support@example.com"
                ),
                license = @License(
                        name = "MIT License",
                        url = "https://opensource.org/licenses/MIT"
                )
        ),
        servers = {
                @Server(url = "http://localhost:8080", description = "Local Development Server")
        },
        security = @SecurityRequirement(name = "bearerAuth")
)
@SecurityScheme(
        name = "bearerAuth",
        description = "JWT Bearer token authentication. Enter: **Bearer &lt;your_token&gt;**",
        scheme = "bearer",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        in = SecuritySchemeIn.HEADER
)
public class OpenApiConfig {
}
