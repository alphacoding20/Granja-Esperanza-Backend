package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.repository;

import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.entity.NovedadPrestamoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NovedadPrestamoJpaRepository extends JpaRepository<NovedadPrestamoEntity, Integer> {
}
