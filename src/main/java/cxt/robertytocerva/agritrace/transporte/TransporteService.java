package cxt.robertytocerva.agritrace.transporte;

import cxt.robertytocerva.agritrace.lotes_cosecha.LoteCosecha;
import cxt.robertytocerva.agritrace.lotes_cosecha.LoteCosechaRepository;
import cxt.robertytocerva.agritrace.usuarios.Usuario;
import cxt.robertytocerva.agritrace.usuarios.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransporteService {

    private final TransporteRepository transporteRepository;
    private final LoteCosechaRepository loteRepository;
    private final UsuarioRepository usuarioRepository;

    public List<TransporteDTO.Response> findAll() {
        return transporteRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public TransporteDTO.Response findById(Long id) {
        Transporte t = transporteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Registro de transporte no encontrado"));
        return convertToResponse(t);
    }

    public List<TransporteDTO.Response> findByUsuarioId(Long idUsuario) {
        return transporteRepository.findByUsuarioRegistro_IdUsuario(idUsuario)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public TransporteDTO.Response create(TransporteDTO.Request request) {
        Transporte t = new Transporte();
        t.setPlacasVehiculo(request.getPlacasVehiculo());
        t.setChofer(request.getChofer());
        t.setCondicionesLimpieza(request.getCondicionesLimpieza());
        t.setDestino(request.getDestino());
        t.setFechaSalida(request.getFechaSalida());

        LoteCosecha lote = loteRepository.findById(request.getIdLote())
                .orElseThrow(() -> new RuntimeException("Lote de cosecha no encontrado"));
        t.setLoteCosecha(lote);

        Usuario user = usuarioRepository.findById(request.getIdUsuarioRegistro())
                .orElseThrow(() -> new RuntimeException("Usuario de registro no encontrado"));
        t.setUsuarioRegistro(user);

        return convertToResponse(transporteRepository.save(t));
    }

    @Transactional
    public TransporteDTO.Response update(Long id, TransporteDTO.Request request) {
        Transporte t = transporteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Registro de transporte no encontrado"));

        t.setPlacasVehiculo(request.getPlacasVehiculo());
        t.setChofer(request.getChofer());
        t.setCondicionesLimpieza(request.getCondicionesLimpieza());
        t.setDestino(request.getDestino());
        t.setFechaSalida(request.getFechaSalida());

        if (request.getIdLote() != null) {
            LoteCosecha lote = loteRepository.findById(request.getIdLote())
                    .orElseThrow(() -> new RuntimeException("Lote de cosecha no encontrado"));
            t.setLoteCosecha(lote);
        }

        if (request.getIdUsuarioRegistro() != null) {
            Usuario user = usuarioRepository.findById(request.getIdUsuarioRegistro())
                    .orElseThrow(() -> new RuntimeException("Usuario de registro no encontrado"));
            t.setUsuarioRegistro(user);
        }

        return convertToResponse(transporteRepository.save(t));
    }

    public void delete(Long id) {
        if (!transporteRepository.existsById(id)) {
            throw new RuntimeException("Registro de transporte no encontrado");
        }
        transporteRepository.deleteById(id);
    }

    private TransporteDTO.Response convertToResponse(Transporte t) {
        return new TransporteDTO.Response(
                t.getIdTransporte(),
                t.getLoteCosecha().getIdLote(),
                t.getLoteCosecha().getCodigoTrazabilidad(),
                t.getPlacasVehiculo(),
                t.getChofer(),
                t.getCondicionesLimpieza(),
                t.getDestino(),
                t.getFechaSalida(),
                t.getUsuarioRegistro().getUsername()
        );
    }
}
