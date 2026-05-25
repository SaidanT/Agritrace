package cxt.robertytocerva.agritrace.auth;

import lombok.*;

public class AuthDTO {

    @Data
    public static class LoginRequest {
        private String username;
        private String password;
    }

    @Data
    public static class RegisterRequest {
        private String username;
        private String email;
        private String password;
        private String rolNombre; // Ej: "USER" o "ADMIN"
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class JwtResponse {
        private String token;
        private Long id;
        private String username;
        private String email;
        private String rol;
    }
}
