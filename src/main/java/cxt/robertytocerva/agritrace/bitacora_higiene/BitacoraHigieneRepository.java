package cxt.robertytocerva.agritrace.bitacora_higiene;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BitacoraHigieneRepository extends JpaRepository<BitacoraHigiene, Long> {
    List<BitacoraHigiene> findByUsuarioRegistro_IdUsuario(Long idUsuario);
}
