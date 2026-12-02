package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.mapper;

import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.dto.ImagenMantenimientoResponse;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.dto.ImagenMantenimientoResponseResumen;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.entity.ImagenMantenimientoEntity;
import org.springframework.stereotype.Component;

@Component
public class ImagenMantenimientoMapper {
    public ImagenMantenimientoResponse toResponse(ImagenMantenimientoEntity entity) {
        if (entity == null) {
            return null;
        }

        Integer idMantenimiento = entity.getMantenimiento() != null
                ? entity.getMantenimiento().getId()
                : null;

        return new ImagenMantenimientoResponse(
                entity.getId(),
                idMantenimiento,
                entity.getUrl()
        );
    }

    public ImagenMantenimientoResponseResumen toResponseResumen(ImagenMantenimientoEntity entity) {
        if (entity == null) {
            return null;
        }

        Integer idMantenimiento = entity.getMantenimiento() != null
                ? entity.getMantenimiento().getId()
                : null;

        return new ImagenMantenimientoResponseResumen(
                entity.getId(),
                entity.getUrl()
        );
    }
}
