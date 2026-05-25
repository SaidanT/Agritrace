package cxt.robertytocerva.agritrace.infraestructura;

import cxt.robertytocerva.agritrace.unidades_productivas.UnidadProductiva;
import cxt.robertytocerva.agritrace.unidades_productivas.UnidadProductivaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InfraestructuraService {

    private final InfraestructuraRepository infraestructuraRepository;
    private final UnidadProductivaRepository unidadRepository;

    public List<InfraestructuraDTO.Response> findAll() {
        return infraestructuraRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public List<InfraestructuraDTO.Response> findByUsuarioId(Long idUsuario) {
        return infraestructuraRepository.findByUsuarioId(idUsuario)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public InfraestructuraDTO.Response findById(Long id) {
        Infraestructura i = infraestructuraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Infraestructura no encontrada"));
        return convertToResponse(i);
    }

    @Transactional
    public InfraestructuraDTO.Response create(InfraestructuraDTO.Request request) {
        Infraestructura i = new Infraestructura();
        i.setTipo(request.getTipo());
        i.setDescripcion(request.getDescripcion());
        i.setEstadoMantenimiento(request.getEstadoMantenimiento());

        UnidadProductiva u = unidadRepository.findById(request.getIdUnidad())
                .orElseThrow(() -> new RuntimeException("Unidad Productiva no encontrada"));
        i.setUnidadProductiva(u);

        return convertToResponse(infraestructuraRepository.save(i));
    }

    @Transactional
    public InfraestructuraDTO.Response update(Long id, InfraestructuraDTO.Request request) {
        Infraestructura i = infraestructuraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Infraestructura no encontrada"));

        i.setTipo(request.getTipo());
        i.setDescripcion(request.getDescripcion());
        i.setEstadoMantenimiento(request.getEstadoMantenimiento());

        if (request.getIdUnidad() != null) {
            UnidadProductiva u = unidadRepository.findById(request.getIdUnidad())
                    .orElseThrow(() -> new RuntimeException("Unidad Productiva no encontrada"));
            i.setUnidadProductiva(u);
        }

        return convertToResponse(infraestructuraRepository.save(i));
    }

    public void delete(Long id) {
        if (!infraestructuraRepository.existsById(id)) {
            throw new RuntimeException("Infraestructura no encontrada");
        }
        infraestructuraRepository.deleteById(id);
    }

    private InfraestructuraDTO.Response convertToResponse(Infraestructura i) {
        return new InfraestructuraDTO.Response(
                i.getIdInfra(),
                i.getUnidadProductiva().getIdUnidad(),
                i.getUnidadProductiva().getNombreUnidad(),
                i.getTipo(),
                i.getDescripcion(),
                i.getEstadoMantenimiento()
        );
    }
}
