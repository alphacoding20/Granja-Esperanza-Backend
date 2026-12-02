package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.repository;

import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.entity.EquipoEntity;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.entity.EstadoEquipo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EquipoJpaRepository extends JpaRepository<EquipoEntity, Integer> {

    Optional<EquipoEntity> findByIdAndEstado(Integer idEquipo, EstadoEquipo estado);

    Optional<EquipoEntity> findByPlacaAndEstado(String placa, EstadoEquipo estado);

    List<EquipoEntity> findByNombreContainingIgnoreCaseAndEstado(String nombre, EstadoEquipo estado);

    List<EquipoEntity> findAllByEstado(EstadoEquipo estado);
}
