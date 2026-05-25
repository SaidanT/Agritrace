package cxt.robertytocerva.agritrace.analisis_agua_suelo;

import lombok.*;
import java.time.LocalDate;

public class AnalisisAguaSueloDTO {

    @Data
    public static class Request {
        private Long idUnidad;
        private Long idUsuarioRegistro;
        private String tipoMuestra;
        private LocalDate fechaMuestreo;
        private String laboratorio;
        private String resultadoMicrobiologico;
        private String estatusAprobacion;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Response {
        private Long idAnalisis;
        private Long idUnidad;
        private String nombreUnidad;
        private String usernameRegistro;
        private String tipoMuestra;
        private LocalDate fechaMuestreo;
        private String laboratorio;
        private String resultadoMicrobiologico;
        private String estatusAprobacion;
    }
}
