package cxt.robertytocerva.agritrace.aplicaciones;

import lombok.*;
import java.time.LocalDate;

public class AplicacionDTO {

    @Data
    public static class Request {
        private Long idUnidad;
        private Long idInsumo;
        private Long idUsuarioRegistro;
        private LocalDate fecha;
        private String dosis;
        private String metodoAplicacion;
        private String objetivoBiologico;
        private String estatusEnvaseVacio;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Response {
        private Long idAplicacion;
        private Long idUnidad;
        private String nombreUnidad;
        private Long idInsumo;
        private String nombreInsumo;
        private String usernameRegistro;
        private LocalDate fecha;
        private String dosis;
        private String metodoAplicacion;
        private String objetivoBiologico;
        private String estatusEnvaseVacio;
    }
}
