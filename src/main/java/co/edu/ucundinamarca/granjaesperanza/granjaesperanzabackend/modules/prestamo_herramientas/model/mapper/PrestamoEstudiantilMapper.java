package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.mapper;

import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.dto.PrestamoEstudiantilRequest;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.dto.PrestamoEstudiantilResponse;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.entity.DetallePrestamoEntity;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.entity.NovedadPrestamoEntity;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.entity.PrestamoEstudiantilEntity;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;

@Component
public class PrestamoEstudiantilMapper {

    private static final ZoneOffset ZONA_COLOMBIA = ZoneOffset.ofHours(-5);

    public PrestamoEstudiantilEntity toEntity(PrestamoEstudiantilRequest request) {
        if (request == null) {
            return null;
        }

        PrestamoEstudiantilEntity entity = new PrestamoEstudiantilEntity();
        entity.setCedula(request.cedula());
        entity.setFechaPrestamo(request.fechaPrestamo() != null
                ? request.fechaPrestamo().withOffsetSameInstant(ZONA_COLOMBIA)
                : OffsetDateTime.now(ZONA_COLOMBIA));
        entity.setDevuelto(request.devuelto() != null ? request.devuelto() : false);
        entity.setFechaDevolucion(request.fechaDevolucion() != null
                ? request.fechaDevolucion().withOffsetSameInstant(ZONA_COLOMBIA)
                : null);

        return entity;
    }

    public PrestamoEstudiantilResponse toResponse(PrestamoEstudiantilEntity entity) {
        if (entity == null) {
            return null;
        }

        List<PrestamoEstudiantilResponse.DetallePrestamoResponse> detallesResponse = entity.getDetalles() == null
                ? List.of()
                : entity.getDetalles().stream()
                .map(this::toDetalleResponse)
                .toList();

        List<PrestamoEstudiantilResponse.NovedadPrestamoResponse> novedadesResponse = entity.getNovedades() == null
                ? List.of()
                : entity.getNovedades().stream()
                .map(this::toNovedadResponse)
                .toList();

        OffsetDateTime fechaPrestamoCol = entity.getFechaPrestamo() != null
                ? entity.getFechaPrestamo().withOffsetSameInstant(ZONA_COLOMBIA)
                : null;

        OffsetDateTime fechaDevolucionCol = entity.getFechaDevolucion() != null
                ? entity.getFechaDevolucion().withOffsetSameInstant(ZONA_COLOMBIA)
                : null;

        return new PrestamoEstudiantilResponse(
                entity.getId(),
                entity.getCedula(),
                fechaPrestamoCol,
                entity.getDevuelto(),
                fechaDevolucionCol,
                detallesResponse,
                novedadesResponse
        );
    }

    private PrestamoEstudiantilResponse.DetallePrestamoResponse toDetalleResponse(DetallePrestamoEntity detalle) {
        int prestada = detalle.getCantidadPrestada() != null ? detalle.getCantidadPrestada() : 0;
        int devuelta = detalle.getCantidadDevuelta() != null ? detalle.getCantidadDevuelta() : 0;
        int perdidaDanada = detalle.getCantidadPerdidaDanada() != null ? detalle.getCantidadPerdidaDanada() : 0;
        int pendiente = Math.max(0, prestada - (devuelta + perdidaDanada));

        Integer idHerramienta = detalle.getHerramienta() != null ? detalle.getHerramienta().getId() : null;
        String nombreHerramienta = detalle.getHerramienta() != null ? detalle.getHerramienta().getNombre() : null;

        return new PrestamoEstudiantilResponse.DetallePrestamoResponse(
                detalle.getId(),
                idHerramienta,
                nombreHerramienta,
                prestada,
                devuelta,
                perdidaDanada,
                pendiente
        );
    }

    private PrestamoEstudiantilResponse.NovedadPrestamoResponse toNovedadResponse(NovedadPrestamoEntity novedad) {
        List<PrestamoEstudiantilResponse.ImagenNovedadPrestamoResponse> imagenesResponse = novedad.getImagenes() == null
                ? List.of()
                : novedad.getImagenes().stream()
                .map(img -> new PrestamoEstudiantilResponse.ImagenNovedadPrestamoResponse(img.getId(), img.getUrl()))
                .toList();

        return new PrestamoEstudiantilResponse.NovedadPrestamoResponse(
                novedad.getId(),
                novedad.getDescripcion(),
                imagenesResponse
        );
    }
}