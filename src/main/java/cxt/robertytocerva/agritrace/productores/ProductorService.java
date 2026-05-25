package cxt.robertytocerva.agritrace.productores;

import cxt.robertytocerva.agritrace.usuarios.Usuario;
import cxt.robertytocerva.agritrace.usuarios.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductorService {

    private final ProductorRepository productorRepository;
    private final UsuarioRepository usuarioRepository;

    public List<ProductorDTO.Response> findAll() {
        return productorRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public List<ProductorDTO.Response> findByUsuarioId(Long idUsuario) {
        return productorRepository.findByUsuarioResponsable_IdUsuario(idUsuario)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public ProductorDTO.Response findById(Long id) {
        Productor p = productorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Productor no encontrado"));
        return convertToResponse(p);
    }

    @Transactional
    public ProductorDTO.Response create(ProductorDTO.Request request) {
        Productor p = new Productor();
        p.setNombre(request.getNombre());
        p.setDireccion(request.getDireccion());
        p.setContacto(request.getContacto());
        
        if (request.getIdUsuarioResponsable() != null) {
            Usuario u = usuarioRepository.findById(request.getIdUsuarioResponsable())
                    .orElseThrow(() -> new RuntimeException("Usuario responsable no encontrado"));
            p.setUsuarioResponsable(u);
        }

        return convertToResponse(productorRepository.save(p));
    }

    @Transactional
    public ProductorDTO.Response update(Long id, ProductorDTO.Request request) {
        Productor p = productorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Productor no encontrado"));
        
        p.setNombre(request.getNombre());
        p.setDireccion(request.getDireccion());
        p.setContacto(request.getContacto());

        if (request.getIdUsuarioResponsable() != null) {
            Usuario u = usuarioRepository.findById(request.getIdUsuarioResponsable())
                    .orElseThrow(() -> new RuntimeException("Usuario responsable no encontrado"));
            p.setUsuarioResponsable(u);
        }

        return convertToResponse(productorRepository.save(p));
    }

    public void delete(Long id) {
        if (!productorRepository.existsById(id)) {
            throw new RuntimeException("Productor no encontrado");
        }
        productorRepository.deleteById(id);
    }

    private ProductorDTO.Response convertToResponse(Productor p) {
        return new ProductorDTO.Response(
                p.getIdProductor(),
                p.getNombre(),
                p.getDireccion(),
                p.getContacto(),
                p.getUsuarioResponsable() != null ? p.getUsuarioResponsable().getUsername() : null
        );
    }
}
