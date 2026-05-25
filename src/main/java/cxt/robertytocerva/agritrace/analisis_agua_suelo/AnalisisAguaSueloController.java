package cxt.robertytocerva.agritrace.analisis_agua_suelo;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/analisis-agua-suelo")
@RequiredArgsConstructor
public class AnalisisAguaSueloController {

    private final AnalisisAguaSueloService analisisAguaSueloService;

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<AnalisisAguaSueloDTO.Response>> getAll() {
        return ResponseEntity.ok(analisisAguaSueloService.findAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<AnalisisAguaSueloDTO.Response> getById(@PathVariable Long id) {
        return ResponseEntity.ok(analisisAguaSueloService.findById(id));
    }

    @GetMapping("/usuario/{idUsuario}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<AnalisisAguaSueloDTO.Response>> getByUsuarioId(@PathVariable Long idUsuario) {
        return ResponseEntity.ok(analisisAguaSueloService.findByUsuarioId(idUsuario));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<AnalisisAguaSueloDTO.Response> create(@RequestBody AnalisisAguaSueloDTO.Request request) {
        return ResponseEntity.ok(analisisAguaSueloService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<AnalisisAguaSueloDTO.Response> update(@PathVariable Long id, @RequestBody AnalisisAguaSueloDTO.Request request) {
        return ResponseEntity.ok(analisisAguaSueloService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        analisisAguaSueloService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
