package cxt.robertytocerva.agritrace.unidades_productivas;

import lombok.*;

public class UnidadProductivaDTO {

    @Data
    public static class Request {
        private Long idProductor;
        private String nombreUnidad;
        private String ubicacionGeografica;
        private String superficie;
        private String cultivoActual;
        private String folioSenasica;
        private String coordenadasLatLong;
        private String urlCroquis;
        private String historialAgricola;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Response {
        private Long idUnidad;
        private Long idProductor;
        private String nombreProductor;
        private String nombreUnidad;
        private String ubicacionGeografica;
        private String superficie;
        private String cultivoActual;
        private String folioSenasica;
        private String coordenadasLatLong;
        private String urlCroquis;
        private String historialAgricola;
    }
}
