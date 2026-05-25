package cxt.robertytocerva.agritrace.infraestructura;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/infraestructura")
@RequiredArgsConstructor
public class InfraestructuraController {

    private final InfraestructuraService infraestructuraService;

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<InfraestructuraDTO.Response>> getAll() {
        return ResponseEntity.ok(infraestructuraService.findAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<InfraestructuraDTO.Response> getById(@PathVariable Long id) {
        return ResponseEntity.ok(infraestructuraService.findById(id));
    }

    @GetMapping("/usuario/{idUsuario}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<InfraestructuraDTO.Response>> getByUsuarioId(@PathVariable Long idUsuario) {
        return ResponseEntity.ok(infraestructuraService.findByUsuarioId(idUsuario));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<InfraestructuraDTO.Response> create(@RequestBody InfraestructuraDTO.Request request) {
        return ResponseEntity.ok(infraestructuraService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<InfraestructuraDTO.Response> update(@PathVariable Long id, @RequestBody InfraestructuraDTO.Request request) {
        return ResponseEntity.ok(infraestructuraService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        infraestructuraService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
