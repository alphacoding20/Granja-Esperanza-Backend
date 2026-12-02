package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "prestamo_estudiantil")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class PrestamoEstudiantilEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "cedula", nullable = false, length = 20)
    private String cedula;

    @Column(name = "fecha_prestamo", nullable = false)
    @Builder.Default
    private OffsetDateTime fechaPrestamo = OffsetDateTime.now(ZoneOffset.of("-05:00"));

    @Column(name = "devuelto", nullable = false)
    @Builder.Default
    private Boolean devuelto = false;

    @Column(name = "fecha_devolucion")
    private OffsetDateTime fechaDevolucion;

    @OneToMany(mappedBy = "prestamoEstudiantil", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetallePrestamoEntity> detalles = new ArrayList<>();

    @OneToMany(mappedBy = "prestamoEstudiantil", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<NovedadPrestamoEntity> novedades = new ArrayList<>();
}
