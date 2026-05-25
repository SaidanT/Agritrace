package cxt.robertytocerva.agritrace.unidades_productivas;

import cxt.robertytocerva.agritrace.productores.Productor;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "unidades_productivas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UnidadProductiva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_unidad")
    private Long idUnidad;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_productor", nullable = false)
    private Productor productor;

    @Column(name = "nombre_unitad", nullable = false, length = 150)
    private String nombreUnidad;

    @Column(name = "ubicacion_geografica", columnDefinition = "TEXT")
    private String ubicacionGeografica;

    @Column(length = 50)
    private String superficie;

    @Column(name = "cultivo_actual", length = 100)
    private String cultivoActual;

    @Column(name = "folio_senasica", length = 100)
    private String folioSenasica;

    @Column(name = "coordenadas_lat_long", length = 100)
    private String coordenadasLatLong;

    @Column(name = "url_croquis", columnDefinition = "TEXT")
    private String urlCroquis;

    @Column(name = "historial_agricola", columnDefinition = "TEXT")
    private String historialAgricola;
}
