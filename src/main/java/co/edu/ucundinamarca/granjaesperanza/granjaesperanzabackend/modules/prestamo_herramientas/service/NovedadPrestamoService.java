package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.service;

import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.mapper.NovedadPrestamoMapper;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.dto.NovedadPrestamoResponse;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.entity.NovedadPrestamoEntity;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.entity.PrestamoEstudiantilEntity;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.repository.NovedadPrestamoJpaRepository;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.shared.exception.RecursoNoEncontradoException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class NovedadPrestamoService {

    private static final ZoneOffset ZONA_COLOMBIA = ZoneOffset.of("-05:00");

    private final NovedadPrestamoJpaRepository novedadPrestamoJpaRepository;
    private final NovedadPrestamoMapper novedadPrestamoMapper;

    public NovedadPrestamoResponse consultarNovedadPorId(Integer id) {
        NovedadPrestamoEntity novedad = novedadPrestamoJpaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Novedad de préstamo no encontrada con ID: " + id));
        return novedadPrestamoMapper.toResponse(novedad);
    }

    public List<NovedadPrestamoResponse> listarNovedades(
            LocalDate fecha,
            LocalDate fechaInicio,
            LocalDate fechaFin,
            Integer idPrestamo,
            String cedula) {

        OffsetDateTime inicioRango = null;
        OffsetDateTime finRango = null;

        if (fecha != null) {
            inicioRango = fecha.atStartOfDay().atOffset(ZONA_COLOMBIA);
            finRango = fecha.atTime(LocalTime.MAX).atOffset(ZONA_COLOMBIA);
        } else {
            if (fechaInicio != null) {
                inicioRango = fechaInicio.atStartOfDay().atOffset(ZONA_COLOMBIA);
            }
            if (fechaFin != null) {
                finRango = fechaFin.atTime(LocalTime.MAX).atOffset(ZONA_COLOMBIA);
            }
        }

        final OffsetDateTime desde = inicioRango;
        final OffsetDateTime hasta = finRango;
        final String cedulaNormalizada = (cedula != null && !cedula.isBlank()) ? cedula.trim() : null;

        return novedadPrestamoJpaRepository.findAll().stream()
                .filter(n -> {
                    PrestamoEstudiantilEntity p = n.getPrestamoEstudiantil();

                    if (idPrestamo != null && (p == null || !idPrestamo.equals(p.getId()))) {
                        return false;
                    }

                    if (cedulaNormalizada != null && (p == null || p.getCedula() == null || !p.getCedula().equalsIgnoreCase(cedulaNormalizada))) {
                        return false;
                    }

                    OffsetDateTime fechaCol = (p != null && p.getFechaPrestamo() != null)
                            ? p.getFechaPrestamo().withOffsetSameInstant(ZONA_COLOMBIA)
                            : null;

                    if (desde != null && (fechaCol == null || fechaCol.isBefore(desde))) {
                        return false;
                    }

                    if (hasta != null && (fechaCol == null || fechaCol.isAfter(hasta))) {
                        return false;
                    }

                    return true;
                })
                .map(novedadPrestamoMapper::toResponse)
                .toList();
    }
}