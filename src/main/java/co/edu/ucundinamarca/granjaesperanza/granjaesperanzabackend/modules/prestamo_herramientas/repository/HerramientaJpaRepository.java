package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.repository;

import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.entity.HerramientaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HerramientaJpaRepository extends JpaRepository<HerramientaEntity, Integer> {
    List<HerramientaEntity> findAllByActivoTrue();
    Optional<HerramientaEntity> findByIdAndActivoTrue(Integer id);
    List<HerramientaEntity> findByNombreContainingIgnoreCaseAndActivoTrue(String nombre);
}
