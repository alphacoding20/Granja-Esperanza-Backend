package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.service;

import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.dto.DevolucionPrestamoRequest;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.dto.PrestamoEstudiantilRequest;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.dto.PrestamoEstudiantilResponse;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.entity.DetallePrestamoEntity;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.entity.HerramientaEntity;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.entity.ImagenNovedadPrestamoEntity;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.entity.NovedadPrestamoEntity;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.entity.PrestamoEstudiantilEntity;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.mapper.PrestamoEstudiantilMapper;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.repository.DetallePrestamoJpaRepository;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.repository.NovedadPrestamoJpaRepository;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.repository.PrestamoEstudiantilJpaRepository;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.repository.HerramientaJpaRepository;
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
public class PrestamoEstudiantilService {

    private static final ZoneOffset ZONA_COLOMBIA = ZoneOffset.ofHours(-5);

    private final PrestamoEstudiantilJpaRepository prestamoEstudiantilJpaRepository;
    private final HerramientaJpaRepository tipoHerramientaJpaRepository;
    private final DetallePrestamoJpaRepository detallePrestamoJpaRepository;
    private final NovedadPrestamoJpaRepository novedadPrestamoJpaRepository;
    private final PrestamoEstudiantilMapper prestamoEstudiantilMapper;

    @Transactional
    public PrestamoEstudiantilResponse crearPrestamoEstudiantil(PrestamoEstudiantilRequest request) {
        PrestamoEstudiantilEntity entity = prestamoEstudiantilMapper.toEntity(request);

        if (entity.getFechaPrestamo() == null) {
            entity.setFechaPrestamo(OffsetDateTime.now(ZONA_COLOMBIA));
        } else {
            entity.setFechaPrestamo(entity.getFechaPrestamo().withOffsetSameInstant(ZONA_COLOMBIA));
        }

        if (entity.getDevuelto() == null) {
            entity.setDevuelto(false);
        }

        PrestamoEstudiantilEntity guardado = prestamoEstudiantilJpaRepository.save(entity);

        if (request.detalles() != null && !request.detalles().isEmpty()) {
            for (PrestamoEstudiantilRequest.DetallePrestamoItemRequest item : request.detalles()) {
                HerramientaEntity herramienta = tipoHerramientaJpaRepository.findById(item.idHerramienta())
                        .orElseThrow(() -> new RuntimeException("Herramienta no encontrada con ID: " + item.idHerramienta()));

                if (Boolean.FALSE.equals(herramienta.getActivo())) {
                    throw new RuntimeException("La herramienta no está activa: " + herramienta.getNombre());
                }

                int disponiblesActuales = herramienta.getDisponibles() != null ? herramienta.getDisponibles() : 0;
                if (disponiblesActuales < item.cantidad()) {
                    throw new RuntimeException("No hay suficientes unidades disponibles para: " + herramienta.getNombre());
                }

                herramienta.setDisponibles(disponiblesActuales - item.cantidad());
                tipoHerramientaJpaRepository.save(herramienta);

                DetallePrestamoEntity detalle = DetallePrestamoEntity.builder()
                        .prestamoEstudiantil(guardado)
                        .herramienta(herramienta)
                        .cantidadPrestada(item.cantidad())
                        .cantidadDevuelta(0)
                        .cantidadPerdidaDanada(0)
                        .build();

                detallePrestamoJpaRepository.save(detalle);
                guardado.getDetalles().add(detalle);
            }
        }

        return prestamoEstudiantilMapper.toResponse(guardado);
    }

    @Transactional
    public PrestamoEstudiantilResponse procesarDevolucion(Integer idPrestamo, DevolucionPrestamoRequest request) {
        PrestamoEstudiantilEntity prestamo = prestamoEstudiantilJpaRepository.findById(idPrestamo)
                .orElseThrow(() -> new RecursoNoEncontradoException("Préstamo estudiantil no encontrado con ID: " + idPrestamo));

        if (Boolean.TRUE.equals(prestamo.getDevuelto())) {
            throw new RuntimeException("El préstamo ya se encuentra cerrado/devuelto");
        }

        for (DevolucionPrestamoRequest.ItemDevolucionRequest itemReq : request.items()) {
            DetallePrestamoEntity detalle = detallePrestamoJpaRepository.findById(itemReq.idDetallePrestamo())
                    .orElseThrow(() -> new RecursoNoEncontradoException("Detalle de préstamo no encontrado con ID: " + itemReq.idDetallePrestamo()));

            if (!detalle.getPrestamoEstudiantil().getId().equals(prestamo.getId())) {
                throw new RuntimeException("El detalle " + itemReq.idDetallePrestamo() + " no pertenece al préstamo " + idPrestamo);
            }

            int devueltaAhora = itemReq.cantidadDevuelta() != null ? itemReq.cantidadDevuelta() : 0;
            int perdidaDanadaAhora = itemReq.cantidadPerdidaDanada() != null ? itemReq.cantidadPerdidaDanada() : 0;

            if (devueltaAhora + perdidaDanadaAhora <= 0) {
                throw new RuntimeException("Debe ingresar al menos una unidad devuelta o perdida/dañada en el detalle " + detalle.getId());
            }

            int prestada = detalle.getCantidadPrestada() != null ? detalle.getCantidadPrestada() : 0;
            int devueltaActual = detalle.getCantidadDevuelta() != null ? detalle.getCantidadDevuelta() : 0;
            int perdidaDanadaActual = detalle.getCantidadPerdidaDanada() != null ? detalle.getCantidadPerdidaDanada() : 0;

            int totalResueltoActual = devueltaActual + perdidaDanadaActual;
            int totalResueltoNuevo = totalResueltoActual + devueltaAhora + perdidaDanadaAhora;

            if (totalResueltoNuevo > prestada) {
                throw new RuntimeException("La cantidad total gestionada (" + totalResueltoNuevo + ") supera la cantidad prestada (" + prestada + ")");
            }

            detalle.setCantidadDevuelta(devueltaActual + devueltaAhora);
            detalle.setCantidadPerdidaDanada(perdidaDanadaActual + perdidaDanadaAhora);
            detallePrestamoJpaRepository.save(detalle);

            HerramientaEntity herramienta = detalle.getHerramienta();
            int disponiblesActuales = herramienta.getDisponibles() != null ? herramienta.getDisponibles() : 0;
            int cantidadTotalActual = herramienta.getCantidad() != null ? herramienta.getCantidad() : 0;

            if (devueltaAhora > 0) {
                herramienta.setDisponibles(disponiblesActuales + devueltaAhora);
            }

            if (perdidaDanadaAhora > 0) {
                int nuevaCantidadTotal = Math.max(0, cantidadTotalActual - perdidaDanadaAhora);
                herramienta.setCantidad(nuevaCantidadTotal);
                if (herramienta.getDisponibles() > nuevaCantidadTotal) {
                    herramienta.setDisponibles(nuevaCantidadTotal);
                }
            }

            tipoHerramientaJpaRepository.save(herramienta);
        }

        if (request.novedad() != null) {
            NovedadPrestamoEntity novedad = NovedadPrestamoEntity.builder()
                    .prestamoEstudiantil(prestamo)
                    .descripcion(request.novedad().descripcion())
                    .build();

            if (request.novedad().urlsImagenes() != null && !request.novedad().urlsImagenes().isEmpty()) {
                for (String url : request.novedad().urlsImagenes()) {
                    if (url != null && !url.isBlank()) {
                        ImagenNovedadPrestamoEntity img = ImagenNovedadPrestamoEntity.builder()
                                .novedadPrestamo(novedad)
                                .url(url.trim())
                                .build();
                        novedad.getImagenes().add(img);
                    }
                }
            }

            NovedadPrestamoEntity novedadGuardada = novedadPrestamoJpaRepository.save(novedad);
            prestamo.getNovedades().add(novedadGuardada);
        }

        List<DetallePrestamoEntity> detallesActualizados = detallePrestamoJpaRepository.findByPrestamoEstudiantilId(idPrestamo);
        boolean todosCompletados = !detallesActualizados.isEmpty() && detallesActualizados.stream().allMatch(d -> {
            int prestada = d.getCantidadPrestada() != null ? d.getCantidadPrestada() : 0;
            int devuelta = d.getCantidadDevuelta() != null ? d.getCantidadDevuelta() : 0;
            int perdidaDanada = d.getCantidadPerdidaDanada() != null ? d.getCantidadPerdidaDanada() : 0;
            return (devuelta + perdidaDanada) == prestada;
        });

        if (todosCompletados) {
            prestamo.setDevuelto(true);
            prestamo.setFechaDevolucion(OffsetDateTime.now(ZONA_COLOMBIA));
        }

        PrestamoEstudiantilEntity actualizado = prestamoEstudiantilJpaRepository.save(prestamo);
        return prestamoEstudiantilMapper.toResponse(actualizado);
    }

    public PrestamoEstudiantilResponse consultarPrestamoEstudiantil(Integer id) {
        PrestamoEstudiantilEntity entity = prestamoEstudiantilJpaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Préstamo estudiantil no encontrado con ID: " + id));
        return prestamoEstudiantilMapper.toResponse(entity);
    }

    public List<PrestamoEstudiantilResponse> obtenerTodosLosPrestamosEstudiantiles(
            String cedula,
            LocalDate fecha,
            LocalDate fechaInicio,
            LocalDate fechaFin,
            Boolean soloActivos) {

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
        final String cedulaLimpia = (cedula != null && !cedula.isBlank()) ? cedula.trim() : null;
        final boolean filtrarSoloActivos = Boolean.TRUE.equals(soloActivos);

        return prestamoEstudiantilJpaRepository.findAll().stream()
                .filter(p -> {
                    if (filtrarSoloActivos && Boolean.TRUE.equals(p.getDevuelto())) {
                        return false;
                    }

                    if (cedulaLimpia != null && (p.getCedula() == null || !p.getCedula().equalsIgnoreCase(cedulaLimpia))) {
                        return false;
                    }

                    OffsetDateTime fechaCol = p.getFechaPrestamo() != null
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
                .map(prestamoEstudiantilMapper::toResponse)
                .toList();
    }

    @Transactional
    public void eliminarPrestamoEstudiantil(Integer id) {
        PrestamoEstudiantilEntity existente = prestamoEstudiantilJpaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Préstamo estudiantil no encontrado con ID: " + id));

        detallePrestamoJpaRepository.deleteByPrestamoEstudiantilId(id);
        prestamoEstudiantilJpaRepository.delete(existente);
    }
}