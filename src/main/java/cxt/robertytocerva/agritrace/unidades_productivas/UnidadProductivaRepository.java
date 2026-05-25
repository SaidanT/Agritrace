package cxt.robertytocerva.agritrace.unidades_productivas;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UnidadProductivaRepository extends JpaRepository<UnidadProductiva, Long> {
    @Query("SELECT u FROM UnidadProductiva u WHERE u.productor.usuarioResponsable.idUsuario = :idUsuario")
    List<UnidadProductiva> findByUsuarioId(@Param("idUsuario") Long idUsuario);
}
