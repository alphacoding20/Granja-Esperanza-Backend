package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "imagen_mantenimiento")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ImagenMantenimientoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_mantenimiento", referencedColumnName = "id", nullable = false)
    private MantenimientoEntity mantenimiento;

    @Column(name = "url", columnDefinition = "TEXT")
    private String url;
}
