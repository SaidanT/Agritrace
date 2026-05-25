package cxt.robertytocerva.agritrace.infraestructura;

import cxt.robertytocerva.agritrace.unidades_productivas.UnidadProductiva;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "infraestructura")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Infraestructura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_infra")
    private Long idInfra;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_unidad", nullable = false)
    private UnidadProductiva unidadProductiva;

    @Column(length = 100)
    private String tipo;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "estado_mantenimiento", length = 100)
    private String estadoMantenimiento;
}
