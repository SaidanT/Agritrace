package cxt.robertytocerva.agritrace.unidades_productivas;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/unidades-productivas")
@RequiredArgsConstructor
public class UnidadProductivaController {

    private final UnidadProductivaService unidadProductivaService;

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<UnidadProductivaDTO.Response>> getAll() {
        return ResponseEntity.ok(unidadProductivaService.findAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<UnidadProductivaDTO.Response> getById(@PathVariable Long id) {
        return ResponseEntity.ok(unidadProductivaService.findById(id));
    }

    @GetMapping("/usuario/{idUsuario}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<UnidadProductivaDTO.Response>> getByUsuarioId(@PathVariable Long idUsuario) {
        return ResponseEntity.ok(unidadProductivaService.findByUsuarioId(idUsuario));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UnidadProductivaDTO.Response> create(@RequestBody UnidadProductivaDTO.Request request) {
        return ResponseEntity.ok(unidadProductivaService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UnidadProductivaDTO.Response> update(@PathVariable Long id, @RequestBody UnidadProductivaDTO.Request request) {
        return ResponseEntity.ok(unidadProductivaService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        unidadProductivaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
