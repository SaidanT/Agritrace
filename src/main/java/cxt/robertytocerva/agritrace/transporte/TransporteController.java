package cxt.robertytocerva.agritrace.transporte;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transporte")
@RequiredArgsConstructor
public class TransporteController {

    private final TransporteService transporteService;

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<TransporteDTO.Response>> getAll() {
        return ResponseEntity.ok(transporteService.findAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<TransporteDTO.Response> getById(@PathVariable Long id) {
        return ResponseEntity.ok(transporteService.findById(id));
    }

    @GetMapping("/usuario/{idUsuario}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<TransporteDTO.Response>> getByUsuarioId(@PathVariable Long idUsuario) {
        return ResponseEntity.ok(transporteService.findByUsuarioId(idUsuario));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<TransporteDTO.Response> create(@RequestBody TransporteDTO.Request request) {
        return ResponseEntity.ok(transporteService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TransporteDTO.Response> update(@PathVariable Long id, @RequestBody TransporteDTO.Request request) {
        return ResponseEntity.ok(transporteService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        transporteService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
