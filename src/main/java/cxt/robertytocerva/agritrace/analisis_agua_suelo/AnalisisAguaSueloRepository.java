package cxt.robertytocerva.agritrace.analisis_agua_suelo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnalisisAguaSueloRepository extends JpaRepository<AnalisisAguaSuelo, Long> {
    List<AnalisisAguaSuelo> findByUsuarioRegistro_IdUsuario(Long idUsuario);
}
