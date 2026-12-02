package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.service;

import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.dto.MantenimientoRequest;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.dto.MantenimientoResponse;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.entity.EquipoEntity;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.entity.ImagenMantenimientoEntity;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.entity.MantenimientoEntity;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.mapper.MantenimientoMapper;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.repository.EquipoJpaRepository;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.repository.MantenimientoJpaRepository;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.shared.exception.RecursoNoEncontradoException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MantenimientoService {

    private final MantenimientoJpaRepository mantenimientoJpaRepository;
    private final EquipoJpaRepository equipoJpaRepository;
    private final MantenimientoMapper mantenimientoMapper;

    @Transactional
    public MantenimientoResponse crearMantenimiento(MantenimientoRequest request) {
        EquipoEntity equipo = equipoJpaRepository.findById(request.idEquipo())
                .orElseThrow(() -> new RecursoNoEncontradoException("Equipo no encontrado con ID: " + request.idEquipo()));

        MantenimientoEntity mantenimiento = mantenimientoMapper.toEntity(request);
        mantenimiento.setEquipo(equipo);

        if (mantenimiento.getFecha() == null) {
            mantenimiento.setFecha(OffsetDateTime.now());
        }

        BigDecimal horasActuales = equipo.getHorasAcumuladas() != null
                ? equipo.getHorasAcumuladas()
                : BigDecimal.ZERO;

        mantenimiento.setHorasAlMantenimiento(horasActuales);
        equipo.setHorasAcumuladas(BigDecimal.ZERO);

        agregarImagenesSiExisten(request.urlsImagenes(), mantenimiento);

        MantenimientoEntity guardado = mantenimientoJpaRepository.save(mantenimiento);
        return mantenimientoMapper.toResponse(guardado);
    }

    @Transactional(readOnly = true)
    public MantenimientoResponse consultarMantenimiento(Integer id) {
        MantenimientoEntity mantenimiento = mantenimientoJpaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Mantenimiento no encontrado con ID: " + id));
        return mantenimientoMapper.toResponse(mantenimiento);
    }

    @Transactional(readOnly = true)
    public List<MantenimientoResponse> obtenerTodosLosMantenimientos() {
        return mantenimientoJpaRepository.findAll().stream()
                .map(mantenimientoMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<MantenimientoResponse> listarPorFecha(LocalDate fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha es obligatoria.");
        }
        return listarPorRangoFechas(fecha, fecha);
    }

    @Transactional(readOnly = true)
    public List<MantenimientoResponse> listarPorRangoFechas(LocalDate fechaInicio, LocalDate fechaFin) {
        if (fechaInicio == null || fechaFin == null) {
            throw new IllegalArgumentException("Las fechas de inicio y fin son obligatorias.");
        }
        if (fechaFin.isBefore(fechaInicio)) {
            throw new IllegalArgumentException("La fecha fin no puede ser anterior a la fecha inicio.");
        }

        ZoneOffset offset = OffsetDateTime.now().getOffset();
        OffsetDateTime inicio = fechaInicio.atStartOfDay().atOffset(offset);
        OffsetDateTime fin = fechaFin.atTime(LocalTime.MAX).atOffset(offset);

        return mantenimientoJpaRepository.findAllByFechaBetweenOrderByFechaDesc(inicio, fin).stream()
                .map(mantenimientoMapper::toResponse)
                .toList();
    }

    @Transactional
    public MantenimientoResponse actualizarMantenimiento(Integer id, MantenimientoRequest request) {
        MantenimientoEntity existente = mantenimientoJpaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Mantenimiento no encontrado con ID: " + id));

        EquipoEntity equipo = equipoJpaRepository.findById(request.idEquipo())
                .orElseThrow(() -> new RecursoNoEncontradoException("Equipo no encontrado con ID: " + request.idEquipo()));

        mantenimientoMapper.updateEntityFromRequest(request, existente);
        existente.setEquipo(equipo);

        MantenimientoEntity actualizado = mantenimientoJpaRepository.save(existente);
        return mantenimientoMapper.toResponse(actualizado);
    }

    @Transactional
    public void eliminarMantenimiento(Integer id) {
        MantenimientoEntity existente = mantenimientoJpaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Mantenimiento no encontrado con ID: " + id));
        mantenimientoJpaRepository.delete(existente);
    }

    private void agregarImagenesSiExisten(List<String> urlsImagenes, MantenimientoEntity mantenimiento) {
        if (urlsImagenes == null || urlsImagenes.isEmpty()) {
            return;
        }

        for (String url : urlsImagenes) {
            if (url != null && !url.isBlank()) {
                ImagenMantenimientoEntity imagen = new ImagenMantenimientoEntity();
                imagen.setUrl(url.trim());
                imagen.setMantenimiento(mantenimiento);
                mantenimiento.getImagenes().add(imagen);
            }
        }
    }
}