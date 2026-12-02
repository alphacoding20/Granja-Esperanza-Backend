package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "herramienta")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class HerramientaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "nombre", nullable = false, length = 50)
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false, length = 50)
    private TipoHerramienta tipo;

    @Column(name = "cantidad", nullable = false)
    private Integer cantidad;

    @Column(name = "disponibles", nullable = false)
    private Integer disponibles;

    @Column(name = "activo", nullable = false)
    private Boolean activo = true;
}
