package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;

@Entity
@Table(name = "registro_uso")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class RegistroUsoEntity {

    private static final ZoneId ZONA_BOGOTA = ZoneId.of("America/Bogota");

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_trabajador", referencedColumnName = "id", nullable = false)
    private TrabajadorEntity trabajador;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_equipo", referencedColumnName = "id", nullable = false)
    private EquipoEntity equipo;

    @Column(name="accesorio")
    private String accesorio;

    @Column(name = "fecha", nullable = false)
    @Builder.Default
    private LocalDate fecha = LocalDate.now(ZONA_BOGOTA);

    @Column(name = "lugarUso", nullable = false)
    private String lugarUso;

    @Column(name = "hora_inicio", nullable = false)
    private LocalTime horaInicio;

    @Column(name = "hora_fin")
    private LocalTime horaFin;

    @Column(name = "horas_inactivo")
    private BigDecimal horasInactivo;

    @Column(name = "usoCombustible")
    private BigDecimal usoCombustible;

    @Column(name = "total_horas", precision = 4, scale = 1)
    private BigDecimal totalHoras;

    @OneToOne(mappedBy = "registroUso", cascade = CascadeType.ALL, orphanRemoval = true)
    private NovedadEntity novedad;
}