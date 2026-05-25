package cxt.robertytocerva.agritrace.transporte;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransporteRepository extends JpaRepository<Transporte, Long> {
    List<Transporte> findByUsuarioRegistro_IdUsuario(Long idUsuario);
}
