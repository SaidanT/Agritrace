package cxt.robertytocerva.agritrace.control_fauna;

import cxt.robertytocerva.agritrace.unidades_productivas.UnidadProductiva;
import cxt.robertytocerva.agritrace.usuarios.Usuario;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "control_fauna")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ControlFauna {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_fauna")
    private Long idFauna;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_unidad", nullable = false)
    private UnidadProductiva unidadProductiva;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario_registro")
    private Usuario usuarioRegistro;

    @Column(name = "tipo_trampa", length = 100)
    private String tipoTrampa;

    @Column(columnDefinition = "TEXT")
    private String ubicacionEspecifica;

    @Column(name = "fecha_revision")
    private LocalDate fechaRevision;

    @Column(columnDefinition = "TEXT")
    private String hallazgos;

    @Column(name = "accion_correctiva", columnDefinition = "TEXT")
    private String accionCorrectiva;
}
