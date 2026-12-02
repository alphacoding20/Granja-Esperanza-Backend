package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.mapper;

import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.dto.NovedadPrestamoResponse;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.dto.NovedadPrestamoResponse.ImagenNovedadPrestamoResponse;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.entity.NovedadPrestamoEntity;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.entity.PrestamoEstudiantilEntity;
import org.springframework.stereotype.Component;

import java.time.ZoneOffset;
import java.util.List;

@Component
public class NovedadPrestamoMapper {

    private static final ZoneOffset ZONA_COLOMBIA = ZoneOffset.of("-05:00");

    public NovedadPrestamoResponse toResponse(NovedadPrestamoEntity entity) {
        if (entity == null) {
            return null;
        }

        PrestamoEstudiantilEntity prestamo = entity.getPrestamoEstudiantil();

        List<ImagenNovedadPrestamoResponse> imagenesResponse = entity.getImagenes() == null
                ? List.of()
                : entity.getImagenes().stream()
                .map(img -> new ImagenNovedadPrestamoResponse(img.getId(), img.getUrl()))
                .toList();

        return new NovedadPrestamoResponse(
                entity.getId(),
                prestamo != null ? prestamo.getId() : null,
                prestamo != null ? prestamo.getCedula() : null,
                (prestamo != null && prestamo.getFechaPrestamo() != null)
                        ? prestamo.getFechaPrestamo().withOffsetSameInstant(ZONA_COLOMBIA)
                        : null,
                entity.getDescripcion(),
                imagenesResponse
        );
    }
}
