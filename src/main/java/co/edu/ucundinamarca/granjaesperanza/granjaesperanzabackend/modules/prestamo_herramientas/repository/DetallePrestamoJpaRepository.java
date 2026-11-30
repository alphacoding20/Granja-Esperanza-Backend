package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.repository;

import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.entity.DetallePrestamoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DetallePrestamoJpaRepository extends JpaRepository<DetallePrestamoEntity, Integer> {

    void deleteByPrestamoEstudiantilId(Integer id);
    List<DetallePrestamoEntity> findByPrestamoEstudiantilId(Integer prestamoEstudiantilId);
}
