package cxt.robertytocerva.agritrace.lotes_cosecha;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoteDetalleDTO {
    private String codigoTrazabilidad;
    private String cantidad;
    private LocalDate fechaCosecha;
    private String nombreProductor;
    private String direccionProductor;
    private String contactoProductor;
    private String nombreUnidad;
    private String cultivoActual;
    private String ubicacionGeografica;
    private String superficie;
    private String folioSenasica;
    private Long idTransporte;
    private String placasVehiculo;
    private String chofer;
    private Boolean condicionesLimpieza;
    private String destino;
    private Instant fechaSalida;
}
