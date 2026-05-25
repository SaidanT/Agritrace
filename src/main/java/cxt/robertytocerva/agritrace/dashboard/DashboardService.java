package cxt.robertytocerva.agritrace.dashboard;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final DashboardRepository dashboardRepository;

    public DashboardDTO getResumenGeneral() {
        return new DashboardDTO(
            dashboardRepository.countProductores(),
            dashboardRepository.countUnidadesProductivas(),
            dashboardRepository.countLotesCosecha(),
            dashboardRepository.countInsumos()
        );
    }

    public DashboardDTO getResumenByUsuario(Long idUsuario) {
        return new DashboardDTO(
            dashboardRepository.countProductoresByUsuario(idUsuario),
            dashboardRepository.countUnidadesByUsuario(idUsuario),
            dashboardRepository.countLotesByUsuario(idUsuario),
            dashboardRepository.countInsumosByUsuario(idUsuario)
        );
    }
}
