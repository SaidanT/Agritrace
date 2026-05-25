package cxt.robertytocerva.agritrace.catalogo_insumos;

import cxt.robertytocerva.agritrace.usuarios.Usuario;
import cxt.robertytocerva.agritrace.usuarios.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InsumoService {

    private final InsumoRepository insumoRepository;
    private final UsuarioRepository usuarioRepository;

    public List<InsumoDTO.Response> findAll() {
        return insumoRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public InsumoDTO.Response findById(Long id) {
        Insumo i = insumoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Insumo no encontrado"));
        return convertToResponse(i);
    }

    public List<InsumoDTO.Response> findByUsuarioId(Long idUsuario) {
        return insumoRepository.findByUsuario_IdUsuario(idUsuario)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public InsumoDTO.Response create(InsumoDTO.Request request) {
        Insumo i = new Insumo();
        i.setNombreComercial(request.getNombreComercial());
        i.setIngredienteActivo(request.getIngredienteActivo());
        i.setTipo(request.getTipo());
        i.setNumeroRegistroAutorizado(request.getNumeroRegistroAutorizado());

        if (request.getIdUsuario() != null) {
            Usuario u = usuarioRepository.findById(request.getIdUsuario())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
            i.setUsuario(u);
        }

        return convertToResponse(insumoRepository.save(i));
    }

    @Transactional
    public InsumoDTO.Response update(Long id, InsumoDTO.Request request) {
        Insumo i = insumoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Insumo no encontrado"));
        i.setNombreComercial(request.getNombreComercial());
        i.setIngredienteActivo(request.getIngredienteActivo());
        i.setTipo(request.getTipo());
        i.setNumeroRegistroAutorizado(request.getNumeroRegistroAutorizado());

        if (request.getIdUsuario() != null) {
            Usuario u = usuarioRepository.findById(request.getIdUsuario())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
            i.setUsuario(u);
        }

        return convertToResponse(insumoRepository.save(i));
    }

    public void delete(Long id) {
        if (!insumoRepository.existsById(id)) {
            throw new RuntimeException("Insumo no encontrado");
        }
        insumoRepository.deleteById(id);
    }

    private InsumoDTO.Response convertToResponse(Insumo i) {
        return new InsumoDTO.Response(
                i.getIdInsumo(),
                i.getNombreComercial(),
                i.getIngredienteActivo(),
                i.getTipo(),
                i.getNumeroRegistroAutorizado(),
                i.getUsuario() != null ? i.getUsuario().getUsername() : null
        );
    }
}
