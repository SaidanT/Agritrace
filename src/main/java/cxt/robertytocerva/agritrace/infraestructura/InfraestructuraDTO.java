package cxt.robertytocerva.agritrace.infraestructura;

import lombok.*;

public class InfraestructuraDTO {

    @Data
    public static class Request {
        private Long idUnidad;
        private String tipo;
        private String descripcion;
        private String estadoMantenimiento;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Response {
        private Long idInfra;
        private Long idUnidad;
        private String nombreUnidad;
        private String tipo;
        private String descripcion;
        private String estadoMantenimiento;
    }
}
