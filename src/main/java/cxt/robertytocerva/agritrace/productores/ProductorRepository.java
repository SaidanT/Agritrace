package cxt.robertytocerva.agritrace.productores;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductorRepository extends JpaRepository<Productor, Long> {
    List<Productor> findByUsuarioResponsable_IdUsuario(Long idUsuario);
}
