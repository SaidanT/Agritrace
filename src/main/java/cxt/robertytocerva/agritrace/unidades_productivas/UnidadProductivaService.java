package cxt.robertytocerva.agritrace.unidades_productivas;

import cxt.robertytocerva.agritrace.productores.Productor;
import cxt.robertytocerva.agritrace.productores.ProductorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UnidadProductivaService {

    private final UnidadProductivaRepository unidadRepository;
    private final ProductorRepository productorRepository;

    public List<UnidadProductivaDTO.Response> findAll() {
        return unidadRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public List<UnidadProductivaDTO.Response> findByUsuarioId(Long idUsuario) {
        return unidadRepository.findByUsuarioId(idUsuario)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public UnidadProductivaDTO.Response findById(Long id) {
        UnidadProductiva u = unidadRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Unidad Productiva no encontrada"));
        return convertToResponse(u);
    }

    @Transactional
    public UnidadProductivaDTO.Response create(UnidadProductivaDTO.Request request) {
        UnidadProductiva u = new UnidadProductiva();
        u.setNombreUnidad(request.getNombreUnidad());
        u.setUbicacionGeografica(request.getUbicacionGeografica());
        u.setSuperficie(request.getSuperficie());
        u.setCultivoActual(request.getCultivoActual());
        u.setFolioSenasica(request.getFolioSenasica());
        u.setCoordenadasLatLong(request.getCoordenadasLatLong());
        u.setUrlCroquis(request.getUrlCroquis());
        u.setHistorialAgricola(request.getHistorialAgricola());

        Productor prod = productorRepository.findById(request.getIdProductor())
                .orElseThrow(() -> new RuntimeException("Productor no encontrado"));
        u.setProductor(prod);

        return convertToResponse(unidadRepository.save(u));
    }

    @Transactional
    public UnidadProductivaDTO.Response update(Long id, UnidadProductivaDTO.Request request) {
        UnidadProductiva u = unidadRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Unidad Productiva no encontrada"));

        u.setNombreUnidad(request.getNombreUnidad());
        u.setUbicacionGeografica(request.getUbicacionGeografica());
        u.setSuperficie(request.getSuperficie());
        u.setCultivoActual(request.getCultivoActual());
        u.setFolioSenasica(request.getFolioSenasica());
        u.setCoordenadasLatLong(request.getCoordenadasLatLong());
        u.setUrlCroquis(request.getUrlCroquis());
        u.setHistorialAgricola(request.getHistorialAgricola());

        if (request.getIdProductor() != null) {
            Productor prod = productorRepository.findById(request.getIdProductor())
                    .orElseThrow(() -> new RuntimeException("Productor no encontrado"));
            u.setProductor(prod);
        }

        return convertToResponse(unidadRepository.save(u));
    }

    public void delete(Long id) {
        if (!unidadRepository.existsById(id)) {
            throw new RuntimeException("Unidad Productiva no encontrada");
        }
        unidadRepository.deleteById(id);
    }

    private UnidadProductivaDTO.Response convertToResponse(UnidadProductiva u) {
        return new UnidadProductivaDTO.Response(
                u.getIdUnidad(),
                u.getProductor().getIdProductor(),
                u.getProductor().getNombre(),
                u.getNombreUnidad(),
                u.getUbicacionGeografica(),
                u.getSuperficie(),
                u.getCultivoActual(),
                u.getFolioSenasica(),
                u.getCoordenadasLatLong(),
                u.getUrlCroquis(),
                u.getHistorialAgricola()
        );
    }
}
