package cxt.robertytocerva.agritrace.aplicaciones;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AplicacionRepository extends JpaRepository<Aplicacion, Long> {
    List<Aplicacion> findByUsuarioRegistro_IdUsuario(Long idUsuario);
}
