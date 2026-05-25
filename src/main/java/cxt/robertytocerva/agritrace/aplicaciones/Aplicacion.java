package cxt.robertytocerva.agritrace.aplicaciones;

import cxt.robertytocerva.agritrace.catalogo_insumos.Insumo;
import cxt.robertytocerva.agritrace.unidades_productivas.UnidadProductiva;
import cxt.robertytocerva.agritrace.usuarios.Usuario;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "aplicaciones")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Aplicacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_aplicacion")
    private Long idAplicacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_unidad", nullable = false)
    private UnidadProductiva unidadProductiva;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_insumo", nullable = false)
    private Insumo insumo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario_registro", nullable = false)
    private Usuario usuarioRegistro;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(length = 50)
    private String dosis;

    @Column(name = "metodo_aplicacion", length = 100)
    private String metodoAplicacion;

    @Column(name = "objetivo_biologico", length = 150)
    private String objetivoBiologico;

    @Column(name = "estatus_envase_vacio", length = 50)
    private String estatusEnvaseVacio;
}
