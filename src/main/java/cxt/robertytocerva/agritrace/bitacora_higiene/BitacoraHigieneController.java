package cxt.robertytocerva.agritrace.bitacora_higiene;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bitacora-higiene")
@RequiredArgsConstructor
public class BitacoraHigieneController {

    private final BitacoraHigieneService bitacoraHigieneService;

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<BitacoraHigieneDTO.Response>> getAll() {
        return ResponseEntity.ok(bitacoraHigieneService.findAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<BitacoraHigieneDTO.Response> getById(@PathVariable Long id) {
        return ResponseEntity.ok(bitacoraHigieneService.findById(id));
    }

    @GetMapping("/usuario/{idUsuario}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<BitacoraHigieneDTO.Response>> getByUsuarioId(@PathVariable Long idUsuario) {
        return ResponseEntity.ok(bitacoraHigieneService.findByUsuarioId(idUsuario));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<BitacoraHigieneDTO.Response> create(@RequestBody BitacoraHigieneDTO.Request request) {
        return ResponseEntity.ok(bitacoraHigieneService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BitacoraHigieneDTO.Response> update(@PathVariable Long id, @RequestBody BitacoraHigieneDTO.Request request) {
        return ResponseEntity.ok(bitacoraHigieneService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        bitacoraHigieneService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
