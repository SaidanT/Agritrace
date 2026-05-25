package cxt.robertytocerva.agritrace.bitacora_higiene;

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
public class BitacoraHigieneService {

    private final BitacoraHigieneRepository higieneRepository;
    private final UnidadProductivaRepository unidadRepository;
    private final UsuarioRepository usuarioRepository;

    public List<BitacoraHigieneDTO.Response> findAll() {
        return higieneRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public List<BitacoraHigieneDTO.Response> findByUsuarioId(Long idUsuario) {
        return higieneRepository.findByUsuarioRegistro_IdUsuario(idUsuario)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public BitacoraHigieneDTO.Response findById(Long id) {
        BitacoraHigiene b = higieneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Registro de higiene no encontrado"));
        return convertToResponse(b);
    }

    @Transactional
    public BitacoraHigieneDTO.Response create(BitacoraHigieneDTO.Request request) {
        BitacoraHigiene b = new BitacoraHigiene();
        b.setTipoLimpieza(request.getTipoLimpieza());
        b.setFechaHora(request.getFechaHora());
        b.setDescripcionAccion(request.getDescripcionAccion());
        b.setEvidenciaUrl(request.getEvidenciaUrl());

        UnidadProductiva u = unidadRepository.findById(request.getIdUnidad())
                .orElseThrow(() -> new RuntimeException("Unidad Productiva no encontrada"));
        b.setUnidadProductiva(u);

        Usuario user = usuarioRepository.findById(request.getIdUsuarioRegistro())
                .orElseThrow(() -> new RuntimeException("Usuario de registro no encontrado"));
        b.setUsuarioRegistro(user);

        return convertToResponse(higieneRepository.save(b));
    }

    @Transactional
    public BitacoraHigieneDTO.Response update(Long id, BitacoraHigieneDTO.Request request) {
        BitacoraHigiene b = higieneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Registro de higiene no encontrado"));

        b.setTipoLimpieza(request.getTipoLimpieza());
        b.setFechaHora(request.getFechaHora());
        b.setDescripcionAccion(request.getDescripcionAccion());
        b.setEvidenciaUrl(request.getEvidenciaUrl());

        if (request.getIdUnidad() != null) {
            UnidadProductiva u = unidadRepository.findById(request.getIdUnidad())
                    .orElseThrow(() -> new RuntimeException("Unidad Productiva no encontrada"));
            b.setUnidadProductiva(u);
        }

        if (request.getIdUsuarioRegistro() != null) {
            Usuario user = usuarioRepository.findById(request.getIdUsuarioRegistro())
                    .orElseThrow(() -> new RuntimeException("Usuario de registro no encontrado"));
            b.setUsuarioRegistro(user);
        }

        return convertToResponse(higieneRepository.save(b));
    }

    public void delete(Long id) {
        if (!higieneRepository.existsById(id)) {
            throw new RuntimeException("Registro de higiene no encontrado");
        }
        higieneRepository.deleteById(id);
    }

    private BitacoraHigieneDTO.Response convertToResponse(BitacoraHigiene b) {
        return new BitacoraHigieneDTO.Response(
                b.getIdHigiene(),
                b.getUnidadProductiva().getIdUnidad(),
                b.getUnidadProductiva().getNombreUnidad(),
                b.getUsuarioRegistro().getUsername(),
                b.getTipoLimpieza(),
                b.getFechaHora(),
                b.getDescripcionAccion(),
                b.getEvidenciaUrl()
        );
    }
}
