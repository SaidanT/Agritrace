package cxt.robertytocerva.agritrace.dashboard;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/resumen")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<DashboardDTO> getResumenGeneral() {
        return ResponseEntity.ok(dashboardService.getResumenGeneral());
    }

    @GetMapping("/resumen/usuario/{idUsuario}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<DashboardDTO> getResumenByUsuario(@PathVariable Long idUsuario) {
        return ResponseEntity.ok(dashboardService.getResumenByUsuario(idUsuario));
    }
}
