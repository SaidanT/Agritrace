package cxt.robertytocerva.agritrace.control_fauna;

import lombok.*;
import java.time.LocalDate;

public class ControlFaunaDTO {

    @Data
    public static class Request {
        private Long idUnidad;
        private Long idUsuarioRegistro;
        private String tipoTrampa;
        private String ubicacionEspecifica;
        private LocalDate fechaRevision;
        private String hallazgos;
        private String accionCorrectiva;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Response {
        private Long idFauna;
        private Long idUnidad;
        private String nombreUnidad;
        private String usernameRegistro;
        private String tipoTrampa;
        private String ubicacionEspecifica;
        private LocalDate fechaRevision;
        private String hallazgos;
        private String accionCorrectiva;
    }
}
