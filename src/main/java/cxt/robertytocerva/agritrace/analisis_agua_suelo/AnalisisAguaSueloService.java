package cxt.robertytocerva.agritrace.analisis_agua_suelo;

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
public class AnalisisAguaSueloService {

    private final AnalisisAguaSueloRepository analisisRepository;
    private final UnidadProductivaRepository unidadRepository;
    private final UsuarioRepository usuarioRepository;

    public List<AnalisisAguaSueloDTO.Response> findAll() {
        return analisisRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public AnalisisAguaSueloDTO.Response findById(Long id) {
        AnalisisAguaSuelo a = analisisRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Análisis no encontrado"));
        return convertToResponse(a);
    }

    public List<AnalisisAguaSueloDTO.Response> findByUsuarioId(Long idUsuario) {
        return analisisRepository.findByUsuarioRegistro_IdUsuario(idUsuario)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public AnalisisAguaSueloDTO.Response create(AnalisisAguaSueloDTO.Request request) {
        AnalisisAguaSuelo a = new AnalisisAguaSuelo();
        a.setTipoMuestra(request.getTipoMuestra());
        a.setFechaMuestreo(request.getFechaMuestreo());
        a.setLaboratorio(request.getLaboratorio());
        a.setResultadoMicrobiologico(request.getResultadoMicrobiologico());
        a.setEstatusAprobacion(request.getEstatusAprobacion());

        UnidadProductiva u = unidadRepository.findById(request.getIdUnidad())
                .orElseThrow(() -> new RuntimeException("Unidad Productiva no encontrada"));
        a.setUnidadProductiva(u);

        if (request.getIdUsuarioRegistro() != null) {
            Usuario user = usuarioRepository.findById(request.getIdUsuarioRegistro())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
            a.setUsuarioRegistro(user);
        }

        return convertToResponse(analisisRepository.save(a));
    }

    @Transactional
    public AnalisisAguaSueloDTO.Response update(Long id, AnalisisAguaSueloDTO.Request request) {
        AnalisisAguaSuelo a = analisisRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Análisis no encontrado"));

        a.setTipoMuestra(request.getTipoMuestra());
        a.setFechaMuestreo(request.getFechaMuestreo());
        a.setLaboratorio(request.getLaboratorio());
        a.setResultadoMicrobiologico(request.getResultadoMicrobiologico());
        a.setEstatusAprobacion(request.getEstatusAprobacion());

        if (request.getIdUnidad() != null) {
            UnidadProductiva u = unidadRepository.findById(request.getIdUnidad())
                    .orElseThrow(() -> new RuntimeException("Unidad Productiva no encontrada"));
            a.setUnidadProductiva(u);
        }

        if (request.getIdUsuarioRegistro() != null) {
            Usuario user = usuarioRepository.findById(request.getIdUsuarioRegistro())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
            a.setUsuarioRegistro(user);
        }

        return convertToResponse(analisisRepository.save(a));
    }

    public void delete(Long id) {
        if (!analisisRepository.existsById(id)) {
            throw new RuntimeException("Análisis no encontrado");
        }
        analisisRepository.deleteById(id);
    }

    private AnalisisAguaSueloDTO.Response convertToResponse(AnalisisAguaSuelo a) {
        return new AnalisisAguaSueloDTO.Response(
                a.getIdAnalisis(),
                a.getUnidadProductiva().getIdUnidad(),
                a.getUnidadProductiva().getNombreUnidad(),
                a.getUsuarioRegistro() != null ? a.getUsuarioRegistro().getUsername() : null,
                a.getTipoMuestra(),
                a.getFechaMuestreo(),
                a.getLaboratorio(),
                a.getResultadoMicrobiologico(),
                a.getEstatusAprobacion()
        );
    }
}
