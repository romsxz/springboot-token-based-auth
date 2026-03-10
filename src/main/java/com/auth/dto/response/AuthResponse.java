package com.auth.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Authentication response containing the JWT token")
public class AuthResponse {

    @JsonProperty("access_token")
    @Schema(description = "Signed JWT access token. Use this in the Authorization header as: Bearer <token>",
            example = "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJhZG1pbkBleGFtcGxlLmNvbSJ9.signature")
    private String accessToken;

    @JsonProperty("token_type")
    @Builder.Default
    @Schema(description = "Token type – always 'Bearer'", example = "Bearer")
    private String tokenType = "Bearer";

    @JsonProperty("expires_in")
    @Schema(description = "Token expiry duration in milliseconds (default: 24h = 86400000ms)", example = "86400000")
    private long expiresIn;
}
