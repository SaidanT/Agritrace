package cxt.robertytocerva.agritrace.transporte;

import cxt.robertytocerva.agritrace.lotes_cosecha.LoteCosecha;
import cxt.robertytocerva.agritrace.usuarios.Usuario;
import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;

@Entity
@Table(name = "transporte")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Transporte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_transporte")
    private Long idTransporte;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_lote", nullable = false)
    private LoteCosecha loteCosecha;

    @Column(name = "placas_vehiculo", length = 20)
    private String placasVehiculo;

    @Column(length = 150)
    private String chofer;

    @Column(name = "condiciones_limpieza")
    private Boolean condicionesLimpieza = false;

    @Column(columnDefinition = "TEXT")
    private String destino;

    @Column(name = "fecha_salida")
    private OffsetDateTime fechaSalida;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario_registro", nullable = false)
    private Usuario usuarioRegistro;
}
