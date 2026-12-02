package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.service;

import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.dto.EquipoRequest;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.dto.EquipoResponse;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.entity.CategoriaEntity;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.entity.EquipoEntity;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.entity.EstadoEquipo;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.mapper.EquipoMapper;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.repository.CategoriaJpaRepository;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.repository.EquipoJpaRepository;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.shared.exception.RecursoNoEncontradoException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EquipoService {

    private final EquipoJpaRepository equipoJpaRepository;
    private final CategoriaJpaRepository categoriaJpaRepository;
    private final EquipoMapper equipoMapper;

    public EquipoResponse crearEquipo(EquipoRequest equipoRequest) {
        CategoriaEntity categoria = categoriaJpaRepository.findById(equipoRequest.idCategoria())
                .orElseThrow(() -> new RecursoNoEncontradoException("Categoría no encontrada con id " + equipoRequest.idCategoria()));

        EquipoEntity equipo = equipoMapper.toEntity(equipoRequest);
        equipo.setCategoria(categoria);
        equipo.setEstado(EstadoEquipo.ACTIVO);
        equipo.setDisponible(true);

        if (equipo.getEstado() == null) {
            equipo.setEstado(EstadoEquipo.ACTIVO);
        }
        if (equipo.getHorasAcumuladas() == null) {
            equipo.setHorasAcumuladas(BigDecimal.valueOf(0.0));
        }

        if (equipo.getHorasTotales() == null) {
            equipo.setHorasTotales(BigDecimal.valueOf(0.0));
        }

        EquipoEntity equipoGuardado = equipoJpaRepository.save(equipo);
        return equipoMapper.toResponse(equipoGuardado);
    }

    public EquipoResponse buscarEquipoPorId(Integer idEquipo) {
        EquipoEntity equipo = equipoJpaRepository.findByIdAndEstado(idEquipo, EstadoEquipo.ACTIVO)
                .orElseThrow(() -> new RecursoNoEncontradoException("Equipo no encontrado con ID: " + idEquipo));
        return equipoMapper.toResponse(equipo);
    }

    public EquipoResponse buscarEquipoPorPlaca(String placa) {
        EquipoEntity equipo = equipoJpaRepository.findByPlacaAndEstado(placa, EstadoEquipo.ACTIVO)
                .orElseThrow(() -> new RecursoNoEncontradoException("Equipo no encontrado con la placa: " + placa));
        return equipoMapper.toResponse(equipo);
    }

    public List<EquipoResponse> buscarEquipoPorNombre(String nombre) {
        return equipoJpaRepository.findByNombreContainingIgnoreCaseAndEstado(nombre, EstadoEquipo.ACTIVO).stream()
                .map(equipoMapper::toResponse)
                .toList();
    }

    public List<EquipoResponse> obtenerTodosLosEquipos() {
        return equipoJpaRepository.findAllByEstado(EstadoEquipo.ACTIVO).stream()
                .map(equipoMapper::toResponse)
                .toList();
    }

    @Transactional
    public EquipoResponse actualizarEquipo(Integer idEquipo, EquipoRequest equipoRequest) {
        EquipoEntity equipoExistente = equipoJpaRepository.findByIdAndEstado(idEquipo, EstadoEquipo.ACTIVO)
                .orElseThrow(() -> new RecursoNoEncontradoException("Equipo no encontrado con ID: " + idEquipo));

        CategoriaEntity categoria = categoriaJpaRepository.findById(equipoRequest.idCategoria())
                .orElseThrow(() -> new RecursoNoEncontradoException("Categoría no encontrada con ID: " + equipoRequest.idCategoria()));

        equipoMapper.updateEntityFromRequest(equipoRequest, equipoExistente);

        equipoExistente.setCategoria(categoria);

        EquipoEntity equipoActualizado = equipoJpaRepository.save(equipoExistente);
        return equipoMapper.toResponse(equipoActualizado);
    }

    public void eliminarEquipo(Integer idEquipo) {
        EquipoEntity equipoExistente = equipoJpaRepository.findById(idEquipo)
                .orElseThrow(() -> new RecursoNoEncontradoException("Equipo no encontrado con ID: " + idEquipo));

        equipoExistente.setEstado(EstadoEquipo.INACTIVO);
        equipoJpaRepository.save(equipoExistente);
    }
}
