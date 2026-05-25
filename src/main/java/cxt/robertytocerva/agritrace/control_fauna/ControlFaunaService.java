package cxt.robertytocerva.agritrace.control_fauna;

import cxt.robertytocerva.agritrace.unidades_productivas.UnidadProductiva;
import cxt.robertytocerva.agritrace.unidades_productivas.UnidadProductivaRepository;
import cxt.robertytocerva.agritrace.usuarios.Usuario;
import cxt.robertytocerva.agritrace.usuarios.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ControlFaunaService {

    private final ControlFaunaRepository faunaRepository;
    private final UnidadProductivaRepository unidadRepository;
    private final UsuarioRepository usuarioRepository;

    public List<ControlFaunaDTO.Response> findAll() {
        return faunaRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public ControlFaunaDTO.Response findById(Long id) {
        ControlFauna c = faunaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Registro de fauna no encontrado"));
        return convertToResponse(c);
    }

    public List<ControlFaunaDTO.Response> findByUsuarioId(Long idUsuario) {
        return faunaRepository.findByUsuarioRegistro_IdUsuario(idUsuario)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public ControlFaunaDTO.Response create(ControlFaunaDTO.Request request) {
        ControlFauna c = new ControlFauna();
        c.setTipoTrampa(request.getTipoTrampa());
        c.setUbicacionEspecifica(request.getUbicacionEspecifica());
        c.setFechaRevision(request.getFechaRevision());
        c.setHallazgos(request.getHallazgos());
        c.setAccionCorrectiva(request.getAccionCorrectiva());

        UnidadProductiva u = unidadRepository.findById(request.getIdUnidad())
                .orElseThrow(() -> new RuntimeException("Unidad Productiva no encontrada"));
        c.setUnidadProductiva(u);

        if (request.getIdUsuarioRegistro() != null) {
            Usuario user = usuarioRepository.findById(request.getIdUsuarioRegistro())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
            c.setUsuarioRegistro(user);
        }

        return convertToResponse(faunaRepository.save(c));
    }

    @Transactional
    public ControlFaunaDTO.Response update(Long id, ControlFaunaDTO.Request request) {
        ControlFauna c = faunaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Registro de fauna no encontrado"));

        c.setTipoTrampa(request.getTipoTrampa());
        c.setUbicacionEspecifica(request.getUbicacionEspecifica());
        c.setFechaRevision(request.getFechaRevision());
        c.setHallazgos(request.getHallazgos());
        c.setAccionCorrectiva(request.getAccionCorrectiva());

        if (request.getIdUnidad() != null) {
            UnidadProductiva u = unidadRepository.findById(request.getIdUnidad())
                    .orElseThrow(() -> new RuntimeException("Unidad Productiva no encontrada"));
            c.setUnidadProductiva(u);
        }

        if (request.getIdUsuarioRegistro() != null) {
            Usuario user = usuarioRepository.findById(request.getIdUsuarioRegistro())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
            c.setUsuarioRegistro(user);
        }

        return convertToResponse(faunaRepository.save(c));
    }

    public void delete(Long id) {
        if (!faunaRepository.existsById(id)) {
            throw new RuntimeException("Registro de fauna no encontrado");
        }
        faunaRepository.deleteById(id);
    }

    private ControlFaunaDTO.Response convertToResponse(ControlFauna c) {
        return new ControlFaunaDTO.Response(
                c.getIdFauna(),
                c.getUnidadProductiva().getIdUnidad(),
                c.getUnidadProductiva().getNombreUnidad(),
                c.getUsuarioRegistro() != null ? c.getUsuarioRegistro().getUsername() : null,
                c.getTipoTrampa(),
                c.getUbicacionEspecifica(),
                c.getFechaRevision(),
                c.getHallazgos(),
                c.getAccionCorrectiva()
        );
    }
}
