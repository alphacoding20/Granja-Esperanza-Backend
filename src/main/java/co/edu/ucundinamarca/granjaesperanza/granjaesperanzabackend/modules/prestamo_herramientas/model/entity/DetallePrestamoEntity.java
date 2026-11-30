package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "detalle_prestamo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class DetallePrestamoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_prestamo_estudiantil", referencedColumnName = "id", nullable = false)
    private PrestamoEstudiantilEntity prestamoEstudiantil;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_herramienta", referencedColumnName = "id", nullable = false)
    private HerramientaEntity herramienta;

    @Column(name = "cantidad_prestada", nullable = false)
    @Builder.Default
    private Integer cantidadPrestada = 0;

    @Column(name = "cantidad_devuelta")
    @Builder.Default
    private Integer cantidadDevuelta = 0;

    @Column(name = "cantidad_perdida_danada")
    @Builder.Default
    private Integer cantidadPerdidaDanada = 0;
}
