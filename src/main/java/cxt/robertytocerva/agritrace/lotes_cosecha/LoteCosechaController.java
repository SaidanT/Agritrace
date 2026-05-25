package cxt.robertytocerva.agritrace.lotes_cosecha;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lotes-cosecha")
@RequiredArgsConstructor
public class LoteCosechaController {

    private final LoteCosechaService loteCosechaService;

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<LoteCosechaDTO.Response>> getAll() {
        return ResponseEntity.ok(loteCosechaService.findAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<LoteCosechaDTO.Response> getById(@PathVariable Long id) {
        return ResponseEntity.ok(loteCosechaService.findById(id));
    }

    @GetMapping("/{id}/detalle")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<LoteDetalleDTO> getDetalleById(@PathVariable Long id) {
        return ResponseEntity.ok(loteCosechaService.findDetalleById(id));
    }

    @GetMapping("/usuario/{idUsuario}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<LoteCosechaDTO.Response>> getByUsuarioId(@PathVariable Long idUsuario) {
        return ResponseEntity.ok(loteCosechaService.findByUsuarioId(idUsuario));
    }

    @GetMapping("/recientes")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<LoteRecienteDTO>> getUltimos5Lotes() {
        return ResponseEntity.ok(loteCosechaService.findUltimos5Lotes());
    }

    @GetMapping("/recientes/usuario/{idUsuario}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<LoteRecienteDTO>> getUltimos5LotesByUsuario(@PathVariable Long idUsuario) {
        return ResponseEntity.ok(loteCosechaService.findUltimos5LotesByUsuario(idUsuario));
    }

    @GetMapping("/buscar")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<Page<LoteBusquedaDTO>> buscarLotes(
            @RequestParam(required = false) String q,
            @RequestParam(defaultValue = "0") int page) {
        return ResponseEntity.ok(loteCosechaService.buscarLotes(q, page));
    }

    @GetMapping("/buscar/usuario/{idUsuario}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<Page<LoteBusquedaDTO>> buscarLotesByUsuario(
            @PathVariable Long idUsuario,
            @RequestParam(required = false) String q,
            @RequestParam(defaultValue = "0") int page) {
        return ResponseEntity.ok(loteCosechaService.buscarLotesByUsuario(idUsuario, q, page));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<LoteCosechaDTO.Response> create(@RequestBody LoteCosechaDTO.Request request) {
        return ResponseEntity.ok(loteCosechaService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<LoteCosechaDTO.Response> update(@PathVariable Long id, @RequestBody LoteCosechaDTO.Request request) {
        return ResponseEntity.ok(loteCosechaService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        loteCosechaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
