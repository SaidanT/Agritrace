package cxt.robertytocerva.agritrace.lotes_cosecha;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoteRecienteDTO {
    private String codigoTrazabilidad;
    private LocalDate fechaCosecha;
    private String nombreUnidad;
    private String nombreProductor;
    private String cantidad;
}
