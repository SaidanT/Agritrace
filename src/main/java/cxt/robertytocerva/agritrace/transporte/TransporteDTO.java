package cxt.robertytocerva.agritrace.transporte;

import lombok.*;
import java.time.OffsetDateTime;

public class TransporteDTO {

    @Data
    public static class Request {
        private Long idLote;
        private String placasVehiculo;
        private String chofer;
        private Boolean condicionesLimpieza;
        private String destino;
        private OffsetDateTime fechaSalida;
        private Long idUsuarioRegistro;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Response {
        private Long idTransporte;
        private Long idLote;
        private String codigoTrazabilidadLote;
        private String placasVehiculo;
        private String chofer;
        private Boolean condicionesLimpieza;
        private String destino;
        private OffsetDateTime fechaSalida;
        private String usernameRegistro;
    }
}
