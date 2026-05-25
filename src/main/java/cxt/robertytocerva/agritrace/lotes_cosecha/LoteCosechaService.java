package cxt.robertytocerva.agritrace.lotes_cosecha;

import cxt.robertytocerva.agritrace.unidades_productivas.UnidadProductiva;
import cxt.robertytocerva.agritrace.unidades_productivas.UnidadProductivaRepository;
import cxt.robertytocerva.agritrace.usuarios.Usuario;
import cxt.robertytocerva.agritrace.usuarios.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LoteCosechaService {

    private final LoteCosechaRepository loteRepository;
    private final UnidadProductivaRepository unidadRepository;
    private final UsuarioRepository usuarioRepository;

    public List<LoteCosechaDTO.Response> findAll() {
        return loteRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public LoteCosechaDTO.Response findById(Long id) {
        LoteCosecha l = loteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lote de cosecha no encontrado"));
        return convertToResponse(l);
    }

    public List<LoteCosechaDTO.Response> findByUsuarioId(Long idUsuario) {
        return loteRepository.findByUsuarioRegistro_IdUsuario(idUsuario)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public List<LoteRecienteDTO> findUltimos5Lotes() {
        return loteRepository.findUltimos5Lotes(PageRequest.of(0, 5));
    }

    public List<LoteRecienteDTO> findUltimos5LotesByUsuario(Long idUsuario) {
        return loteRepository.findUltimos5LotesByUsuario(idUsuario, PageRequest.of(0, 5));
    }

    public Page<LoteBusquedaDTO> buscarLotes(String q, int page) {
        return loteRepository.buscarLotes(q, PageRequest.of(page, 4));
    }

    public Page<LoteBusquedaDTO> buscarLotesByUsuario(Long idUsuario, String q, int page) {
        return loteRepository.buscarLotesByUsuario(idUsuario, q, PageRequest.of(page, 4));
    }

    public LoteDetalleDTO findDetalleById(Long idLote) {
        LoteDetalleDTO detalle = loteRepository.findDetalleById(idLote);
        if (detalle == null) {
            throw new RuntimeException("Lote de cosecha no encontrado");
        }
        return detalle;
    }

    @Transactional
    public LoteCosechaDTO.Response create(LoteCosechaDTO.Request request) {
        LoteCosecha l = new LoteCosecha();
        l.setFechaCosecha(request.getFechaCosecha());
        l.setCantidad(request.getCantidad());
        l.setCodigoTrazabilidad(request.getCodigoTrazabilidad());

        UnidadProductiva u = unidadRepository.findById(request.getIdUnidad())
                .orElseThrow(() -> new RuntimeException("Unidad Productiva no encontrada"));
        l.setUnidadProductiva(u);

        if (request.getIdUsuarioRegistro() != null) {
            Usuario user = usuarioRepository.findById(request.getIdUsuarioRegistro())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
            l.setUsuarioRegistro(user);
        }

        return convertToResponse(loteRepository.save(l));
    }

    @Transactional
    public LoteCosechaDTO.Response update(Long id, LoteCosechaDTO.Request request) {
        LoteCosecha l = loteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lote de cosecha no encontrado"));

        l.setFechaCosecha(request.getFechaCosecha());
        l.setCantidad(request.getCantidad());
        l.setCodigoTrazabilidad(request.getCodigoTrazabilidad());

        if (request.getIdUnidad() != null) {
            UnidadProductiva u = unidadRepository.findById(request.getIdUnidad())
                    .orElseThrow(() -> new RuntimeException("Unidad Productiva no encontrada"));
            l.setUnidadProductiva(u);
        }

        if (request.getIdUsuarioRegistro() != null) {
            Usuario user = usuarioRepository.findById(request.getIdUsuarioRegistro())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
            l.setUsuarioRegistro(user);
        }

        return convertToResponse(loteRepository.save(l));
    }

    public void delete(Long id) {
        if (!loteRepository.existsById(id)) {
            throw new RuntimeException("Lote de cosecha no encontrado");
        }
        loteRepository.deleteById(id);
    }

    private LoteCosechaDTO.Response convertToResponse(LoteCosecha l) {
        return new LoteCosechaDTO.Response(
                l.getIdLote(),
                l.getUnidadProductiva().getIdUnidad(),
                l.getUnidadProductiva().getNombreUnidad(),
                l.getUsuarioRegistro() != null ? l.getUsuarioRegistro().getUsername() : null,
                l.getFechaCosecha(),
                l.getCantidad(),
                l.getCodigoTrazabilidad()
        );
    }
}
