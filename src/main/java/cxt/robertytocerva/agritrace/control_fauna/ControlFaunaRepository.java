package cxt.robertytocerva.agritrace.control_fauna;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ControlFaunaRepository extends JpaRepository<ControlFauna, Long> {
    List<ControlFauna> findByUsuarioRegistro_IdUsuario(Long idUsuario);
}
