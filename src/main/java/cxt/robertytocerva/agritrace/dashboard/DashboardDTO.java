package cxt.robertytocerva.agritrace.dashboard;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashboardDTO {
    private long totalProductores;
    private long totalUnidadesProductivas;
    private long totalLotesCosecha;
    private long totalInsumos;
}
