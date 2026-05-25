package cxt.robertytocerva.agritrace.lotes_cosecha;

import lombok.*;
import java.time.LocalDate;

public class LoteCosechaDTO {

    @Data
    public static class Request {
        private Long idUnidad;
        private Long idUsuarioRegistro;
        private LocalDate fechaCosecha;
        private String cantidad;
        private String codigoTrazabilidad;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Response {
        private Long idLote;
        private Long idUnidad;
        private String nombreUnidad;
        private String usernameRegistro;
        private LocalDate fechaCosecha;
        private String cantidad;
        private String codigoTrazabilidad;
    }
}
