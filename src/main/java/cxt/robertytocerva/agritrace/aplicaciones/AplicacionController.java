package cxt.robertytocerva.agritrace.aplicaciones;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/aplicaciones")
@RequiredArgsConstructor
public class AplicacionController {

    private final AplicacionService aplicacionService;

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<AplicacionDTO.Response>> getAll() {
        return ResponseEntity.ok(aplicacionService.findAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<AplicacionDTO.Response> getById(@PathVariable Long id) {
        return ResponseEntity.ok(aplicacionService.findById(id));
    }

    @GetMapping("/usuario/{idUsuario}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<AplicacionDTO.Response>> getByUsuarioId(@PathVariable Long idUsuario) {
        return ResponseEntity.ok(aplicacionService.findByUsuarioId(idUsuario));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<AplicacionDTO.Response> create(@RequestBody AplicacionDTO.Request request) {
        return ResponseEntity.ok(aplicacionService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<AplicacionDTO.Response> update(@PathVariable Long id, @RequestBody AplicacionDTO.Request request) {
        return ResponseEntity.ok(aplicacionService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        aplicacionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
