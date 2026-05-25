package cxt.robertytocerva.agritrace.analisis_agua_suelo;

import cxt.robertytocerva.agritrace.unidades_productivas.UnidadProductiva;
import cxt.robertytocerva.agritrace.usuarios.Usuario;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "analisis_agua_suelo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AnalisisAguaSuelo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_analisis")
    private Long idAnalisis;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_unidad", nullable = false)
    private UnidadProductiva unidadProductiva;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario_registro")
    private Usuario usuarioRegistro;

    @Column(name = "tipo_muestra", length = 50)
    private String tipoMuestra;

    @Column(name = "fecha_muestreo")
    private LocalDate fechaMuestreo;

    @Column(length = 150)
    private String laboratorio;

    @Column(name = "resultado_microbiologico", columnDefinition = "TEXT")
    private String resultadoMicrobiologico;

    @Column(name = "estatus_aprobacion", length = 50)
    private String estatusAprobacion;
}
