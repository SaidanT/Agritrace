package cxt.robertytocerva.agritrace.control_fauna;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/control-fauna")
@RequiredArgsConstructor
public class ControlFaunaController {

    private final ControlFaunaService controlFaunaService;

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<ControlFaunaDTO.Response>> getAll() {
        return ResponseEntity.ok(controlFaunaService.findAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<ControlFaunaDTO.Response> getById(@PathVariable Long id) {
        return ResponseEntity.ok(controlFaunaService.findById(id));
    }

    @GetMapping("/usuario/{idUsuario}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<ControlFaunaDTO.Response>> getByUsuarioId(@PathVariable Long idUsuario) {
        return ResponseEntity.ok(controlFaunaService.findByUsuarioId(idUsuario));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ControlFaunaDTO.Response> create(@RequestBody ControlFaunaDTO.Request request) {
        return ResponseEntity.ok(controlFaunaService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ControlFaunaDTO.Response> update(@PathVariable Long id, @RequestBody ControlFaunaDTO.Request request) {
        return ResponseEntity.ok(controlFaunaService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        controlFaunaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
