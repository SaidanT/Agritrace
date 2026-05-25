package cxt.robertytocerva.agritrace.dashboard;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class DashboardRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public long countProductores() {
        return entityManager.createQuery("SELECT COUNT(p) FROM Productor p", Long.class).getSingleResult();
    }

    public long countUnidadesProductivas() {
        return entityManager.createQuery("SELECT COUNT(u) FROM UnidadProductiva u", Long.class).getSingleResult();
    }

    public long countLotesCosecha() {
        return entityManager.createQuery("SELECT COUNT(l) FROM LoteCosecha l", Long.class).getSingleResult();
    }

    public long countInsumos() {
        return entityManager.createQuery("SELECT COUNT(i) FROM Insumo i", Long.class).getSingleResult();
    }

    public long countProductoresByUsuario(Long idUsuario) {
        return entityManager.createQuery("SELECT COUNT(p) FROM Productor p WHERE p.usuarioResponsable.idUsuario = :idUsuario", Long.class)
                .setParameter("idUsuario", idUsuario).getSingleResult();
    }

    public long countUnidadesByUsuario(Long idUsuario) {
        return entityManager.createQuery("SELECT COUNT(u) FROM UnidadProductiva u WHERE u.productor.usuarioResponsable.idUsuario = :idUsuario", Long.class)
                .setParameter("idUsuario", idUsuario).getSingleResult();
    }

    public long countLotesByUsuario(Long idUsuario) {
        return entityManager.createQuery("SELECT COUNT(l) FROM LoteCosecha l WHERE l.usuarioRegistro.idUsuario = :idUsuario", Long.class)
                .setParameter("idUsuario", idUsuario).getSingleResult();
    }

    public long countInsumosByUsuario(Long idUsuario) {
        return entityManager.createQuery("SELECT COUNT(i) FROM Insumo i WHERE i.usuario.idUsuario = :idUsuario", Long.class)
                .setParameter("idUsuario", idUsuario).getSingleResult();
    }
}
