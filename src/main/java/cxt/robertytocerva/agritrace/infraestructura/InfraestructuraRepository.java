package cxt.robertytocerva.agritrace.infraestructura;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InfraestructuraRepository extends JpaRepository<Infraestructura, Long> {
    @Query("SELECT i FROM Infraestructura i WHERE i.unidadProductiva.productor.usuarioResponsable.idUsuario = :idUsuario")
    List<Infraestructura> findByUsuarioId(@Param("idUsuario") Long idUsuario);
}
