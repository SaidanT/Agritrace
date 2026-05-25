package cxt.robertytocerva.agritrace.catalogo_insumos;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/insumos")
@RequiredArgsConstructor
public class InsumoController {

    private final InsumoService insumoService;

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<InsumoDTO.Response>> getAll() {
        return ResponseEntity.ok(insumoService.findAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<InsumoDTO.Response> getById(@PathVariable Long id) {
        return ResponseEntity.ok(insumoService.findById(id));
    }

    @GetMapping("/usuario/{idUsuario}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<InsumoDTO.Response>> getByUsuarioId(@PathVariable Long idUsuario) {
        return ResponseEntity.ok(insumoService.findByUsuarioId(idUsuario));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<InsumoDTO.Response> create(@RequestBody InsumoDTO.Request request) {
        return ResponseEntity.ok(insumoService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<InsumoDTO.Response> update(@PathVariable Long id, @RequestBody InsumoDTO.Request request) {
        return ResponseEntity.ok(insumoService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        insumoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
