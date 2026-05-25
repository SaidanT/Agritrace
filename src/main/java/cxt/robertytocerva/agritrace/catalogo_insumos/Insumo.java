package cxt.robertytocerva.agritrace.catalogo_insumos;

import cxt.robertytocerva.agritrace.usuarios.Usuario;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "catalogo_insumos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Insumo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_insumo")
    private Long idInsumo;

    @Column(name = "nombre_comercial", nullable = false, length = 150)
    private String nombreComercial;

    @Column(name = "ingrediente_activo", length = 150)
    private String ingredienteActivo;

    @Column(length = 100)
    private String tipo;

    @Column(name = "numero_registro_autorizado", length = 100)
    private String numeroRegistroAutorizado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;
}
