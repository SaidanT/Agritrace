package cxt.robertytocerva.agritrace.lotes_cosecha;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoteBusquedaDTO {
    private Long idLote;
    private String codigoTrazabilidad;
    private String nombreProductor;
    private String cultivoActual;
}
