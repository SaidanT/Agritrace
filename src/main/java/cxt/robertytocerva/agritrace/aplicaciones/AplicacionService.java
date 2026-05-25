package cxt.robertytocerva.agritrace.aplicaciones;

import cxt.robertytocerva.agritrace.catalogo_insumos.Insumo;
import cxt.robertytocerva.agritrace.catalogo_insumos.InsumoRepository;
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
public class AplicacionService {

    private final AplicacionRepository aplicacionRepository;
    private final UnidadProductivaRepository unidadRepository;
    private final InsumoRepository insumoRepository;
    private final UsuarioRepository usuarioRepository;

    public List<AplicacionDTO.Response> findAll() {
        return aplicacionRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public List<AplicacionDTO.Response> findByUsuarioId(Long idUsuario) {
        return aplicacionRepository.findByUsuarioRegistro_IdUsuario(idUsuario)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public AplicacionDTO.Response findById(Long id) {
        Aplicacion a = aplicacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aplicación no encontrada"));
        return convertToResponse(a);
    }

    @Transactional
    public AplicacionDTO.Response create(AplicacionDTO.Request request) {
        Aplicacion a = new Aplicacion();
        a.setFecha(request.getFecha());
        a.setDosis(request.getDosis());
        a.setMetodoAplicacion(request.getMetodoAplicacion());
        a.setObjetivoBiologico(request.getObjetivoBiologico());
        a.setEstatusEnvaseVacio(request.getEstatusEnvaseVacio());

        UnidadProductiva u = unidadRepository.findById(request.getIdUnidad())
                .orElseThrow(() -> new RuntimeException("Unidad Productiva no encontrada"));
        a.setUnidadProductiva(u);

        Insumo ins = insumoRepository.findById(request.getIdInsumo())
                .orElseThrow(() -> new RuntimeException("Insumo no encontrado"));
        a.setInsumo(ins);

        Usuario user = usuarioRepository.findById(request.getIdUsuarioRegistro())
                .orElseThrow(() -> new RuntimeException("Usuario de registro no encontrado"));
        a.setUsuarioRegistro(user);

        return convertToResponse(aplicacionRepository.save(a));
    }

    @Transactional
    public AplicacionDTO.Response update(Long id, AplicacionDTO.Request request) {
        Aplicacion a = aplicacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aplicación no encontrada"));

        a.setFecha(request.getFecha());
        a.setDosis(request.getDosis());
        a.setMetodoAplicacion(request.getMetodoAplicacion());
        a.setObjetivoBiologico(request.getObjetivoBiologico());
        a.setEstatusEnvaseVacio(request.getEstatusEnvaseVacio());

        if (request.getIdUnidad() != null) {
            UnidadProductiva u = unidadRepository.findById(request.getIdUnidad())
                    .orElseThrow(() -> new RuntimeException("Unidad Productiva no encontrada"));
            a.setUnidadProductiva(u);
        }

        if (request.getIdInsumo() != null) {
            Insumo ins = insumoRepository.findById(request.getIdInsumo())
                    .orElseThrow(() -> new RuntimeException("Insumo no encontrado"));
            a.setInsumo(ins);
        }

        if (request.getIdUsuarioRegistro() != null) {
            Usuario user = usuarioRepository.findById(request.getIdUsuarioRegistro())
                    .orElseThrow(() -> new RuntimeException("Usuario de registro no encontrado"));
            a.setUsuarioRegistro(user);
        }

        return convertToResponse(aplicacionRepository.save(a));
    }

    public void delete(Long id) {
        if (!aplicacionRepository.existsById(id)) {
            throw new RuntimeException("Aplicación no encontrada");
        }
        aplicacionRepository.deleteById(id);
    }

    private AplicacionDTO.Response convertToResponse(Aplicacion a) {
        return new AplicacionDTO.Response(
                a.getIdAplicacion(),
                a.getUnidadProductiva().getIdUnidad(),
                a.getUnidadProductiva().getNombreUnidad(),
                a.getInsumo().getIdInsumo(),
                a.getInsumo().getNombreComercial(),
                a.getUsuarioRegistro().getUsername(),
                a.getFecha(),
                a.getDosis(),
                a.getMetodoAplicacion(),
                a.getObjetivoBiologico(),
                a.getEstatusEnvaseVacio()
        );
    }
}
