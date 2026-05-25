package cxt.robertytocerva.agritrace.lotes_cosecha;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoteCosechaRepository extends JpaRepository<LoteCosecha, Long> {
    List<LoteCosecha> findByUsuarioRegistro_IdUsuario(Long idUsuario);

    @Query("SELECT new cxt.robertytocerva.agritrace.lotes_cosecha.LoteRecienteDTO(" +
           "l.codigoTrazabilidad, l.fechaCosecha, " +
           "l.unidadProductiva.nombreUnidad, l.unidadProductiva.productor.nombre, l.cantidad) " +
           "FROM LoteCosecha l ORDER BY l.idLote DESC")
    List<LoteRecienteDTO> findUltimos5Lotes(Pageable pageable);

    @Query("SELECT new cxt.robertytocerva.agritrace.lotes_cosecha.LoteRecienteDTO(" +
           "l.codigoTrazabilidad, l.fechaCosecha, " +
           "l.unidadProductiva.nombreUnidad, l.unidadProductiva.productor.nombre, l.cantidad) " +
           "FROM LoteCosecha l WHERE l.usuarioRegistro.idUsuario = :idUsuario ORDER BY l.idLote DESC")
    List<LoteRecienteDTO> findUltimos5LotesByUsuario(@Param("idUsuario") Long idUsuario, Pageable pageable);

    @Query("SELECT new cxt.robertytocerva.agritrace.lotes_cosecha.LoteBusquedaDTO(" +
           "l.idLote, l.codigoTrazabilidad, l.unidadProductiva.productor.nombre, l.unidadProductiva.cultivoActual) " +
           "FROM LoteCosecha l " +
           "WHERE (:q IS NULL OR :q = '' " +
           "OR LOWER(l.codigoTrazabilidad) LIKE LOWER(CONCAT('%', :q, '%')) " +
           "OR LOWER(l.unidadProductiva.productor.nombre) LIKE LOWER(CONCAT('%', :q, '%')) " +
           "OR LOWER(l.unidadProductiva.cultivoActual) LIKE LOWER(CONCAT('%', :q, '%'))) " +
           "ORDER BY l.idLote DESC")
    Page<LoteBusquedaDTO> buscarLotes(@Param("q") String q, Pageable pageable);

    @Query("SELECT new cxt.robertytocerva.agritrace.lotes_cosecha.LoteBusquedaDTO(" +
           "l.idLote, l.codigoTrazabilidad, l.unidadProductiva.productor.nombre, l.unidadProductiva.cultivoActual) " +
           "FROM LoteCosecha l " +
           "WHERE l.usuarioRegistro.idUsuario = :idUsuario " +
           "AND (:q IS NULL OR :q = '' " +
           "OR LOWER(l.codigoTrazabilidad) LIKE LOWER(CONCAT('%', :q, '%')) " +
           "OR LOWER(l.unidadProductiva.productor.nombre) LIKE LOWER(CONCAT('%', :q, '%')) " +
           "OR LOWER(l.unidadProductiva.cultivoActual) LIKE LOWER(CONCAT('%', :q, '%'))) " +
           "ORDER BY l.idLote DESC")
    Page<LoteBusquedaDTO> buscarLotesByUsuario(@Param("idUsuario") Long idUsuario, @Param("q") String q, Pageable pageable);

    @Query(value = "SELECT " +
           "lc.codigo_trazabilidad, lc.cantidad, lc.fecha_cosecha, " +
           "p.nombre AS nombre_productor, p.direccion AS direccion_productor, p.contacto AS contacto_productor, " +
           "up.nombre_unitad, up.cultivo_actual, up.ubicacion_geografica, up.superficie, up.folio_senasica, " +
           "t.id_transporte, t.placas_vehiculo, t.chofer, t.condiciones_limpieza, t.destino, t.fecha_salida " +
           "FROM lotes_cosecha lc " +
           "INNER JOIN unidades_productivas up ON lc.id_unidad = up.id_unidad " +
           "INNER JOIN productores p ON up.id_productor = p.id_productor " +
           "LEFT JOIN transporte t ON t.id_lote = lc.id_lote " +
           "WHERE lc.id_lote = :idLote",
           nativeQuery = true)
    LoteDetalleDTO findDetalleById(@Param("idLote") Long idLote);
}
