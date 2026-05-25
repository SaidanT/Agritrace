package cxt.robertytocerva.agritrace.catalogo_insumos;

import lombok.*;

public class InsumoDTO {

    @Data
    public static class Request {
        private String nombreComercial;
        private String ingredienteActivo;
        private String tipo;
        private String numeroRegistroAutorizado;
        private Long idUsuario;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Response {
        private Long idInsumo;
        private String nombreComercial;
        private String ingredienteActivo;
        private String tipo;
        private String numeroRegistroAutorizado;
        private String usernameUsuario;
    }
}
