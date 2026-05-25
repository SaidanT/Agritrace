package cxt.robertytocerva.agritrace.bitacora_higiene;

import lombok.*;
import java.time.OffsetDateTime;

public class BitacoraHigieneDTO {

    @Data
    public static class Request {
        private Long idUnidad;
        private Long idUsuarioRegistro;
        private String tipoLimpieza;
        private OffsetDateTime fechaHora;
        private String descripcionAccion;
        private String evidenciaUrl;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Response {
        private Long idHigiene;
        private Long idUnidad;
        private String nombreUnidad;
        private String usernameRegistro;
        private String tipoLimpieza;
        private OffsetDateTime fechaHora;
        private String descripcionAccion;
        private String evidenciaUrl;
    }
}
