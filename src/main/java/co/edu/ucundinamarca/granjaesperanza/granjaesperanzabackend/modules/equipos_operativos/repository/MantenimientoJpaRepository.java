package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.repository;

import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.entity.MantenimientoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.OffsetDateTime;
import java.util.List;

public interface MantenimientoJpaRepository extends JpaRepository<MantenimientoEntity, Integer> {

    List<MantenimientoEntity> findAllByFechaBetweenOrderByFechaDesc(
            OffsetDateTime inicio,
            OffsetDateTime fin
    );
}
