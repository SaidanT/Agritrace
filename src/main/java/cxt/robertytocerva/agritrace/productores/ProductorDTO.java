package cxt.robertytocerva.agritrace.productores;

import lombok.*;

public class ProductorDTO {

    @Data
    public static class Request {
        private String nombre;
        private String direccion;
        private String contacto;
        private Long idUsuarioResponsable;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Response {
        private Long idProductor;
        private String nombre;
        private String direccion;
        private String contacto;
        private String usernameResponsable;
    }
}
