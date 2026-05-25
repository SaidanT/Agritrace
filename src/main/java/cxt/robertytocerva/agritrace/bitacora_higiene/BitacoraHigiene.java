package cxt.robertytocerva.agritrace.bitacora_higiene;

import cxt.robertytocerva.agritrace.unidades_productivas.UnidadProductiva;
import cxt.robertytocerva.agritrace.usuarios.Usuario;
import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;

@Entity
@Table(name = "bitacora_higiene")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BitacoraHigiene {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_higiene")
    private Long idHigiene;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_unidad", nullable = false)
    private UnidadProductiva unidadProductiva;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario_registro", nullable = false)
    private Usuario usuarioRegistro;

    @Column(name = "tipo_limpieza", length = 100)
    private String tipoLimpieza;

    @Column(name = "fecha_hora")
    private OffsetDateTime fechaHora;

    @Column(name = "descripcion_accion", columnDefinition = "TEXT")
    private String descripcionAccion;

    @Column(name = "evidencia_url", columnDefinition = "TEXT")
    private String evidenciaUrl;
}
